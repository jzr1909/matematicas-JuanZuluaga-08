package com.sena.adso;

import com.sena.adso.client.CuadraticaProveedorClient;
import com.sena.adso.controller.SimuladorController;
import com.sena.adso.dto.SimuladorRequest;
import com.sena.adso.dto.SimuladorResponse;
import com.sena.adso.exception.GlobalExceptionHandler;
import com.sena.adso.service.SimuladorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.ExpectedCount;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;

import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withStatus;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class AdsoApplicationTests {

	private static final String URL_PROVEEDOR = "http://localhost:8080";

	private MockRestServiceServer mockServer;
	private MockMvc mockMvc;

	@BeforeEach
	void prepararEntorno() {
		RestClient.Builder builder = RestClient.builder();
		mockServer = MockRestServiceServer.bindTo(builder).build();

		CuadraticaProveedorClient cliente = new CuadraticaProveedorClient(URL_PROVEEDOR, builder);
		SimuladorService servicio = new SimuladorService(cliente);
		SimuladorController controlador = new SimuladorController(servicio);

		mockMvc = MockMvcBuilders.standaloneSetup(controlador)
				.setControllerAdvice(new GlobalExceptionHandler())
				.build();
	}

	@Test
	void casoExitosoDebeRetornar200ConTiempoVueloYAlturaMaxima() throws Exception {
		mockServer.expect(ExpectedCount.once(), requestTo(URL_PROVEEDOR + "/api/cuadratica/raices"))
				.andExpect(method(HttpMethod.POST))
				.andRespond(withSuccess(
						"{\"tipo\":\"REALES_DISTINTAS\",\"raices\":[-0.07,4.16]}",
						MediaType.APPLICATION_JSON
				));

		mockServer.expect(ExpectedCount.once(), requestTo(URL_PROVEEDOR + "/api/cuadratica/vertice"))
				.andExpect(method(HttpMethod.POST))
				.andRespond(withSuccess(
						"{\"x\":2.04,\"y\":21.91}",
						MediaType.APPLICATION_JSON
				));

		SimuladorRequest request = new SimuladorRequest();
		request.setVelocidadInicial(new BigDecimal("20"));
		request.setAlturaInicial(new BigDecimal("1.5"));

		String cuerpoJson = "{\"velocidadInicial\":20,\"alturaInicial\":1.5}";

		String respuestaJson = mockMvc.perform(post("/api/simulador/proyectil")
						.contentType(MediaType.APPLICATION_JSON)
						.content(cuerpoJson))
				.andExpect(status().isOk())
				.andReturn()
				.getResponse()
				.getContentAsString();

		assertNotNull(request.getVelocidadInicial());
		assertNotNull(request.getAlturaInicial());
		assertTrue(respuestaJson.contains("4.16"));
		assertTrue(respuestaJson.contains("21.91"));

		SimuladorResponse referencia = new SimuladorResponse(new BigDecimal("4.16"), new BigDecimal("21.91"));
		assertEquals(0, new BigDecimal("4.16").compareTo(referencia.getTiempoVuelo()));
		assertEquals(0, new BigDecimal("21.91").compareTo(referencia.getAlturaMaxima()));

		mockServer.verify();
	}

	@Test
	void datosInvalidosDebeRetornar400SinLlamarAlProveedor() throws Exception {
		mockServer.expect(ExpectedCount.never(), requestTo(URL_PROVEEDOR + "/api/cuadratica/raices"));
		mockServer.expect(ExpectedCount.never(), requestTo(URL_PROVEEDOR + "/api/cuadratica/vertice"));

		String cuerpoInvalido = "{\"velocidadInicial\":0,\"alturaInicial\":1.5}";

		mockMvc.perform(post("/api/simulador/proyectil")
						.contentType(MediaType.APPLICATION_JSON)
						.content(cuerpoInvalido))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.codigo").value("SOLICITUD_INVALIDA"));

		mockServer.verify();
	}

	@Test
	void proveedorResponde400DebeRetornar422ConMensajeDelProveedor() throws Exception {
		String mensajeProveedor = "El discriminante es negativo";

		mockServer.expect(ExpectedCount.once(), requestTo(URL_PROVEEDOR + "/api/cuadratica/raices"))
				.andExpect(method(HttpMethod.POST))
				.andRespond(withStatus(HttpStatus.BAD_REQUEST)
						.contentType(MediaType.APPLICATION_JSON)
						.body("{\"codigo\":\"DATOS_INVALIDOS\",\"mensaje\":\"" + mensajeProveedor + "\"}"));

		String cuerpoValido = "{\"velocidadInicial\":20,\"alturaInicial\":1.5}";

		mockMvc.perform(post("/api/simulador/proyectil")
						.contentType(MediaType.APPLICATION_JSON)
						.content(cuerpoValido))
				.andExpect(status().isUnprocessableEntity())
				.andExpect(jsonPath("$.codigo").value("DATOS_RECHAZADOS"))
				.andExpect(jsonPath("$.mensaje").value(containsString(mensajeProveedor)));

		mockServer.verify();
	}

	@Test
	void proveedorResponde500DebeRetornar503ConProveedorNoDisponible() throws Exception {
		mockServer.expect(ExpectedCount.once(), requestTo(URL_PROVEEDOR + "/api/cuadratica/raices"))
				.andExpect(method(HttpMethod.POST))
				.andRespond(withStatus(HttpStatus.INTERNAL_SERVER_ERROR)
						.contentType(MediaType.APPLICATION_JSON)
						.body("{\"error\":\"Falla interna\"}"));

		String cuerpoValido = "{\"velocidadInicial\":20,\"alturaInicial\":1.5}";

		mockMvc.perform(post("/api/simulador/proyectil")
						.contentType(MediaType.APPLICATION_JSON)
						.content(cuerpoValido))
				.andExpect(status().isServiceUnavailable())
				.andExpect(jsonPath("$.codigo").value("PROVEEDOR_NO_DISPONIBLE"));

		mockServer.verify();
	}
}
