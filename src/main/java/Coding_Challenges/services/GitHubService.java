package Coding_Challenges.services;

import Coding_Challenges.models.GitHubEvent;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class GitHubService {
    private static final String GITHUB_API_URl = "https://api.github.com/users/%s/events";
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public GitHubService() {
        this.httpClient = HttpClient.newHttpClient();
        this.objectMapper = new ObjectMapper();
    }

    /**
     * Busca os Eventos de um utilizador do GitHub
     *
     * @param username Nome do utilizador
     * @return List.of(events) Lista de Eventos
     */
    public List<GitHubEvent> getUsersEvents(String username) {
        try {
            String url = String.format(GITHUB_API_URl, username);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Accept", "application/vnd.github.v3+json")
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            if (response.statusCode() != 200) {
                System.err.println("Erro na API: " + response.statusCode());
                return new ArrayList<>();
            }

            String jsonResponse = response.body();
            GitHubEvent[] events = objectMapper.readValue(jsonResponse, GitHubEvent[].class);
            return List.of(events);
        } catch (Exception e) {
            System.err.println("Erro ao buscar eventos: " + e.getMessage());
            System.exit(-1);
            return new ArrayList<>();
        }
    }

}
