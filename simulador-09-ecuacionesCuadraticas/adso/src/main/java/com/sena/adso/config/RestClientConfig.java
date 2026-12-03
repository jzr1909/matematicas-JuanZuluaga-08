package com.sena.adso.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import java.time.Duration;

@Configuration
public class RestClientConfig {

    private static final Duration TIMEOUT_DOS_SEGUNDOS = Duration.ofSeconds(2);

    @Bean
    public RestClient.Builder restClientBuilder() {
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(TIMEOUT_DOS_SEGUNDOS);
        requestFactory.setReadTimeout(TIMEOUT_DOS_SEGUNDOS);

        return RestClient.builder()
                .requestFactory(requestFactory);
    }
}