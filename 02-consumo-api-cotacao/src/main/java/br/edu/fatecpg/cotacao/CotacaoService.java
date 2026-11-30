package br.edu.fatecpg.cotacao;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/** Consome a AwesomeAPI e converte o JSON em um objeto Cotacao. */
public class CotacaoService {

    private static final String URL_BASE = "https://economia.awesomeapi.com.br/json/last/";

    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    public Cotacao consultar(String par) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL_BASE + par))
                .header("Accept", "application/json")
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("Par de moedas inválido ou API indisponível (HTTP " + response.statusCode() + ").");
        }

        // O JSON vem como {"USDBRL": {...}}: a chave é o par sem o hífen
        JsonNode no = mapper.readTree(response.body()).get(par.replace("-", ""));
        if (no == null) {
            throw new IOException("A API não retornou dados para " + par + ".");
        }

        return new Cotacao(
                par,
                no.path("name").asText(),
                no.path("bid").asText(),
                no.path("ask").asText(),
                no.path("high").asText(),
                no.path("low").asText(),
                no.path("pctChange").asText(),
                no.path("create_date").asText());
    }
}
