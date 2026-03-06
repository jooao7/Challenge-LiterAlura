package br.com.alura.literAlura.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.logging.Logger;

public class APIconsumption {
    private static final Logger LOGGER = Logger.getLogger(APIconsumption.class.getName());
    private final HttpClient client = HttpClient.newBuilder()
            .followRedirects(HttpClient.Redirect.ALWAYS)
            .build();

    public String getData(String urlAddress) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(urlAddress))
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                LOGGER.severe("Failed to fetch data. HTTP status code: " + response.statusCode());
                throw new RuntimeException("Erro na requisição: Código " + response.statusCode());
            }

            String json = response.body();
            if (json == null || json.isBlank()) {
                LOGGER.severe("Empty response from API");
                throw new RuntimeException("Resposta da API vazia");
            }

            return json;

        } catch (IOException | InterruptedException e) {
            LOGGER.severe("Error during API request: " + e.getMessage());
            Thread.currentThread().interrupt();
            throw new RuntimeException("Erro ao conectar com a API", e);
        }
    }
}