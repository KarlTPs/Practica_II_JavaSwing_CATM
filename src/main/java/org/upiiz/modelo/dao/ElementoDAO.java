package org.upiiz.modelo.dao;

import org.upiiz.modelo.Elemento;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class ElementoDAO {
    private static final String BASE_URL = "https://practica-ii-backend-catm.onrender.com/aeropuertos";
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public ElementoDAO() {
        this.httpClient = HttpClient.newHttpClient();
        this.objectMapper = new ObjectMapper();
        this.objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    // GET - Obtener todos los elementos
    public List<Elemento> obtenerTodos() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request,
                HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            return objectMapper.readValue(response.body(),
                    new TypeReference<List<Elemento>>() {});
        }
        return new ArrayList<>();
    }

    // GET con ID - Obtener un elemento específico
    public Elemento obtenerPorId(Long id) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + id))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request,
                HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            return objectMapper.readValue(response.body(), Elemento.class);
        }
        return null;
    }

    // POST - Crear nuevo elemento
    public Elemento crear(Elemento elemento) throws Exception {
        String jsonBody = objectMapper.writeValueAsString(elemento);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        HttpResponse<String> response = httpClient.send(request,
                HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 201 || response.statusCode() == 200) {
            return objectMapper.readValue(response.body(), Elemento.class);
        }
        return null;
    }

    // PUT - Actualizar elemento existente
    public Elemento actualizar(Long id, Elemento elemento) throws Exception {
        String jsonBody = objectMapper.writeValueAsString(elemento);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + id))
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        HttpResponse<String> response = httpClient.send(request,
                HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            return objectMapper.readValue(response.body(), Elemento.class);
        }
        return null;
    }

    // DELETE - Eliminar elemento
    public boolean eliminar(Long id) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + id))
                .DELETE()
                .build();

        HttpResponse<String> response = httpClient.send(request,
                HttpResponse.BodyHandlers.ofString());

        return response.statusCode() == 204 || response.statusCode() == 200;
    }
}