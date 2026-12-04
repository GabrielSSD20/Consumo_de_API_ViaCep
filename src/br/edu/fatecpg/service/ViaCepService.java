package br.edu.fatecpg.service;
import br.edu.fatecpg.model.Endereco;
import com.google.gson.Gson;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.io.IOException;
import java.net.URI;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ViaCepService {

    private final HttpClient client = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    public Endereco consultar(String cep) throws IOException, InterruptedException {

        String url = "https://viacep.com.br/ws/" + cep + "/json/";

        URI uri = URI.create(url);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(uri)
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        String json = response.body();

        JsonObject jsonObject = JsonParser.parseString(json).getAsJsonObject();

        if (jsonObject.has("erro")) {
            return null;
        }

        Endereco endereco = gson.fromJson(json, Endereco.class);

        return endereco;
    }
}
