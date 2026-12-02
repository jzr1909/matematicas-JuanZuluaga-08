package com.sena.adso.client;

import com.sena.adso.dto.EcuacionCuadraticaRequest;
import com.sena.adso.dto.RaicesResponse;
import com.sena.adso.dto.VerticeResponse;
import com.sena.adso.exception.DatosRechazadosException;
import com.sena.adso.exception.ProveedorNoDisponibleException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class CuadraticaProveedorClient {

    private static final BigDecimal GRAVEDAD_NEGATIVA = new BigDecimal("-4.9");
    private static final Duration TIMEOUT_DOS_SEGUNDOS = Duration.ofSeconds(2);
    private static final Pattern PATRON_MENSAJE_JSON = Pattern.compile("\"mensaje\"\\s*:\\s*\"([^\"]*)\"");

    private final RestClient restClient;

    public CuadraticaProveedorClient(@Value("${proveedor.url}") String proveedorUrl) {
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(TIMEOUT_DOS_SEGUNDOS);
        requestFactory.setReadTimeout(TIMEOUT_DOS_SEGUNDOS);

        this.restClient = RestClient.builder()
                .baseUrl(proveedorUrl)
                .requestFactory(requestFactory)
                .build();
    }

    public RaicesResponse consultarRaices(BigDecimal velocidadInicial, BigDecimal alturaInicial) {
        EcuacionCuadraticaRequest cuerpo = crearSolicitudEcuacion(velocidadInicial, alturaInicial);
        return ejecutarPost("/api/cuadratica/raices", cuerpo, RaicesResponse.class);
    }

    public VerticeResponse consultarVertice(BigDecimal velocidadInicial, BigDecimal alturaInicial) {
        EcuacionCuadraticaRequest cuerpo = crearSolicitudEcuacion(velocidadInicial, alturaInicial);
        return ejecutarPost("/api/cuadratica/vertice", cuerpo, VerticeResponse.class);
    }

    private EcuacionCuadraticaRequest crearSolicitudEcuacion(BigDecimal velocidadInicial, BigDecimal alturaInicial) {
        return new EcuacionCuadraticaRequest(GRAVEDAD_NEGATIVA, velocidadInicial, alturaInicial);
    }

    private <T> T ejecutarPost(String ruta, EcuacionCuadraticaRequest cuerpo, Class<T> tipoRespuesta) {
        try {
            return restClient.post()
                    .uri(ruta)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(cuerpo)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (request, response) -> {
                        throw mapearErrorCliente(response.getStatusCode(), response.getBody().readAllBytes());
                    })
                    .onStatus(HttpStatusCode::is5xxServerError, (request, response) -> {
                        throw new ProveedorNoDisponibleException("El servicio de matematicas respondio con error interno");
                    })
                    .body(tipoRespuesta);
        } catch (DatosRechazadosException | ProveedorNoDisponibleException ex) {
            throw ex;
        } catch (RestClientResponseException ex) {
            int codigo = ex.getStatusCode().value();
            if (codigo == 400) {
                throw mapearErrorCliente(ex.getStatusCode(), ex.getResponseBodyAsByteArray());
            }
            if (ex.getStatusCode().is5xxServerError()) {
                throw new ProveedorNoDisponibleException("El servicio de matematicas no esta disponible");
            }
            throw new ProveedorNoDisponibleException("Error de comunicacion con el servicio de matematicas");
        } catch (RestClientException ex) {
            throw new ProveedorNoDisponibleException("El servicio de matematicas no respondio a tiempo o no esta disponible");
        } catch (Exception ex) {
            throw new ProveedorNoDisponibleException("No fue posible consultar el servicio de matematicas");
        }
    }

    private RuntimeException mapearErrorCliente(HttpStatusCode statusCode, byte[] cuerpoBytes) {
        String cuerpoTexto = cuerpoBytes == null ? "" : new String(cuerpoBytes, StandardCharsets.UTF_8);
        if (statusCode.value() == 400) {
            String mensajeProveedor = extraerMensajeError(cuerpoTexto);
            return new DatosRechazadosException(mensajeProveedor);
        }
        return new ProveedorNoDisponibleException("El servicio de matematicas rechazo la solicitud");
    }

    private String extraerMensajeError(String cuerpoTexto) {
        if (cuerpoTexto != null && !cuerpoTexto.isBlank()) {
            Matcher matcher = PATRON_MENSAJE_JSON.matcher(cuerpoTexto);
            if (matcher.find() && !matcher.group(1).isBlank()) {
                return matcher.group(1);
            }
            return cuerpoTexto.trim();
        }
        return "Datos rechazados por el servicio de matematicas";
    }
}