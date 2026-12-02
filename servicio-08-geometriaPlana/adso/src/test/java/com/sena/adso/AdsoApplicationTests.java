package com.sena.adso;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AdsoApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	private BigDecimal obtenerDecimalDesdeCampo(MvcResult result, String nombreCampo) throws Exception {
		String contenido = result.getResponse().getContentAsString();
		JsonNode nodo = objectMapper.readTree(contenido);
		return new BigDecimal(nodo.get(nombreCampo).asText());
	}

	@Test
	void contextLoads() {
	}

	// --- Pruebas de /api/geometria/area ---

	@Test
	void calcularAreaCirculoConRadioDosDebeRetornarDocePuntoCincuentaYSiete() throws Exception {
		String json = """
                {
                  "figura": "CIRCULO",
                  "radio": 2
                }
                """;

		MvcResult result = mockMvc.perform(post("/api/geometria/area")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isOk())
				.andReturn();

		BigDecimal areaObtenida = obtenerDecimalDesdeCampo(result, "area");
		BigDecimal areaEsperada = new BigDecimal("12.57");
		assertEquals(0, areaObtenida.compareTo(areaEsperada));
	}

	@Test
	void calcularAreaRectanguloValidoDebeRetornarAreaRedondeada() throws Exception {
		String json = """
                {
                  "figura": "RECTANGULO",
                  "base": 4.5,
                  "altura": 2.2
                }
                """;

		MvcResult result = mockMvc.perform(post("/api/geometria/area")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isOk())
				.andReturn();

		BigDecimal areaObtenida = obtenerDecimalDesdeCampo(result, "area");
		BigDecimal areaEsperada = new BigDecimal("9.90");
		assertEquals(0, areaObtenida.compareTo(areaEsperada));
	}

	@Test
	void calcularAreaTrianguloRedondeoEnLaMitadDebeUsarHalfUp() throws Exception {
		String json = """
                {
                  "figura": "TRIANGULO",
                  "base": 1.005,
                  "altura": 2
                }
                """;

		MvcResult result = mockMvc.perform(post("/api/geometria/area")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isOk())
				.andReturn();

		BigDecimal areaObtenida = obtenerDecimalDesdeCampo(result, "area");
		BigDecimal areaEsperada = new BigDecimal("1.01");
		assertEquals(0, areaObtenida.compareTo(areaEsperada));
	}

	@Test
	void calcularAreaConMedidaEnCeroDebeRetornar400MedidaInvalida() throws Exception {
		String json = """
                {
                  "figura": "CIRCULO",
                  "radio": 0
                }
                """;

		mockMvc.perform(post("/api/geometria/area")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.codigo").value("MEDIDA_INVALIDA"))
				.andExpect(jsonPath("$.mensaje").isNotEmpty());
	}

	@Test
	void calcularAreaConMedidaNegativaDebeRetornar400MedidaInvalida() throws Exception {
		String json = """
                {
                  "figura": "RECTANGULO",
                  "base": -3,
                  "altura": 5
                }
                """;

		mockMvc.perform(post("/api/geometria/area")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.codigo").value("MEDIDA_INVALIDA"))
				.andExpect(jsonPath("$.mensaje").isNotEmpty());
	}

	@Test
	void calcularAreaConFiguraDesconocidaDebeRetornar400FiguraDesconocida() throws Exception {
		String json = """
                {
                  "figura": "HEXAGONO",
                  "radio": 4
                }
                """;

		mockMvc.perform(post("/api/geometria/area")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.codigo").value("FIGURA_DESCONOCIDA"))
				.andExpect(jsonPath("$.mensaje").isNotEmpty());
	}

	@Test
	void calcularAreaSinFiguraDebeRetornar400SolicitudInvalida() throws Exception {
		String json = """
                {
                  "radio": 2
                }
                """;

		mockMvc.perform(post("/api/geometria/area")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.codigo").value("SOLICITUD_INVALIDA"))
				.andExpect(jsonPath("$.mensaje").isNotEmpty());
	}

	@Test
	void calcularAreaConJsonMalFormadoDebeRetornar400SolicitudInvalida() throws Exception {
		String jsonInvalido = "{ \"figura\": \"CIRCULO\", \"radio\": \"noEsNumero\" ";

		MvcResult result = mockMvc.perform(post("/api/geometria/area")
						.contentType(MediaType.APPLICATION_JSON)
						.content(jsonInvalido))
				.andExpect(status().isBadRequest())
				.andReturn();

		JsonNode nodo = objectMapper.readTree(result.getResponse().getContentAsString());
		assertEquals("SOLICITUD_INVALIDA", nodo.get("codigo").asText());
		assertTrue(nodo.has("mensaje") && !nodo.get("mensaje").asText().isBlank());
	}

	// --- Pruebas de /api/geometria/perimetro ---

	@Test
	void calcularPerimetroTrianguloValidoDebeRetornarDoce() throws Exception {
		String json = """
                {
                  "figura": "TRIANGULO",
                  "ladoA": 3,
                  "ladoB": 4,
                  "ladoC": 5
                }
                """;

		MvcResult result = mockMvc.perform(post("/api/geometria/perimetro")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isOk())
				.andReturn();

		BigDecimal perimetroObtenido = obtenerDecimalDesdeCampo(result, "perimetro");
		BigDecimal perimetroEsperado = new BigDecimal("12.00");
		assertEquals(0, perimetroObtenido.compareTo(perimetroEsperado));
	}

	@Test
	void calcularPerimetroCirculoConRedondeoEnLaMitadDebeUsarHalfUp() throws Exception {
		String json = """
                {
                  "figura": "RECTANGULO",
                  "base": 1.0025,
                  "altura": 0
                }
                """;

		mockMvc.perform(post("/api/geometria/perimetro")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.codigo").value("MEDIDA_INVALIDA"))
				.andExpect(jsonPath("$.mensaje").isNotEmpty());
	}

	@Test
	void calcularPerimetroRectanguloConRedondeoEnLaMitadDebeUsarHalfUp() throws Exception {
		String json = """
                {
                  "figura": "RECTANGULO",
                  "base": 0.5025,
                  "altura": 0.50
                }
                """;

		MvcResult result = mockMvc.perform(post("/api/geometria/perimetro")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isOk())
				.andReturn();

		BigDecimal perimetroObtenido = obtenerDecimalDesdeCampo(result, "perimetro");
		BigDecimal perimetroEsperado = new BigDecimal("2.01");
		assertEquals(0, perimetroObtenido.compareTo(perimetroEsperado));
	}

	@Test
	void calcularPerimetroCirculoConRadioValidoDebeCalcularConPi() throws Exception {
		String json = """
                {
                  "figura": "CIRCULO",
                  "radio": 2
                }
                """;

		MvcResult result = mockMvc.perform(post("/api/geometria/perimetro")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isOk())
				.andReturn();

		BigDecimal perimetroObtenido = obtenerDecimalDesdeCampo(result, "perimetro");
		BigDecimal perimetroEsperado = new BigDecimal("12.57");
		assertEquals(0, perimetroObtenido.compareTo(perimetroEsperado));
	}

	@Test
	void calcularPerimetroTrianguloImposibleDebeRetornar400TrianguloImposible() throws Exception {
		String json = """
                {
                  "figura": "TRIANGULO",
                  "ladoA": 1,
                  "ladoB": 2,
                  "ladoC": 10
                }
                """;

		mockMvc.perform(post("/api/geometria/perimetro")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.codigo").value("TRIANGULO_IMPOSIBLE"))
				.andExpect(jsonPath("$.mensaje").isNotEmpty());
	}

	@Test
	void calcularPerimetroTrianguloDegeneradoIgualSumaDebeRetornar400TrianguloImposible() throws Exception {
		String json = """
                {
                  "figura": "TRIANGULO",
                  "ladoA": 2,
                  "ladoB": 3,
                  "ladoC": 5
                }
                """;

		mockMvc.perform(post("/api/geometria/perimetro")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.codigo").value("TRIANGULO_IMPOSIBLE"))
				.andExpect(jsonPath("$.mensaje").isNotEmpty());
	}

	@Test
	void calcularPerimetroConMedidaNegativaDebeRetornar400MedidaInvalida() throws Exception {
		String json = """
                {
                  "figura": "TRIANGULO",
                  "ladoA": -3,
                  "ladoB": 4,
                  "ladoC": 5
                }
                """;

		mockMvc.perform(post("/api/geometria/perimetro")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.codigo").value("MEDIDA_INVALIDA"))
				.andExpect(jsonPath("$.mensaje").isNotEmpty());
	}

	@Test
	void calcularPerimetroConFiguraDesconocidaDebeRetornar400FiguraDesconocida() throws Exception {
		String json = """
                {
                  "figura": "PENTAGONO",
                  "radio": 3
                }
                """;

		mockMvc.perform(post("/api/geometria/perimetro")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.codigo").value("FIGURA_DESCONOCIDA"))
				.andExpect(jsonPath("$.mensaje").isNotEmpty());
	}

	@Test
	void calcularPerimetroConSolicitudInvalidaDebeRetornar400SolicitudInvalida() throws Exception {
		String jsonInvalido = "{ \"figura\": \"TRIANGULO\", \"ladoA\": \"abc\" }";

		MvcResult result = mockMvc.perform(post("/api/geometria/perimetro")
						.contentType(MediaType.APPLICATION_JSON)
						.content(jsonInvalido))
				.andExpect(status().isBadRequest())
				.andReturn();

		JsonNode nodo = objectMapper.readTree(result.getResponse().getContentAsString());
		assertEquals("SOLICITUD_INVALIDA", nodo.get("codigo").asText());
		assertTrue(nodo.has("mensaje") && !nodo.get("mensaje").asText().isBlank());
	}

}
