package br.edu.poo.m0016.service;

import br.edu.poo.m0016.model.Cliente;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ViaCepService {

    // Consulta um CEP na API ViaCEP
    public Cliente consultarCep(String cep) {

        // Remove caracteres que não sejam números
        cep = cep.replaceAll("\\D", "");

        // Verifica se o CEP possui 8 dígitos
        if (!cep.matches("\\d{8}")) {
            System.out.println("CEP inválido! Informe 8 números.");
            return null;
        }

        try {
            // Cria o cliente HTTP
            HttpClient clienteHttp = HttpClient.newHttpClient();

            // Monta a requisição para a API
            HttpRequest requisicao = HttpRequest.newBuilder()
                    .uri(URI.create("https://viacep.com.br/ws/" + cep + "/json/"))
                    .GET()
                    .build();

            // Envia a requisição e recebe a resposta
            HttpResponse<String> resposta = clienteHttp.send(
                    requisicao,
                    HttpResponse.BodyHandlers.ofString()
            );

            // Converte a resposta JSON
            JsonObject json = JsonParser.parseString(resposta.body())
                    .getAsJsonObject();

            // Verifica se o CEP existe
            if (json.has("erro") && json.get("erro").getAsBoolean()) {
                System.out.println("CEP não encontrado.");
                return null;
            }

            // Cria um cliente e preenche os dados do endereço
            Cliente cliente = new Cliente();

            cliente.setCep(cep);
            cliente.setLogradouro(json.get("logradouro").getAsString());
            cliente.setBairro(json.get("bairro").getAsString());
            cliente.setCidade(json.get("localidade").getAsString());
            cliente.setUf(json.get("uf").getAsString());
            cliente.setComplemento(json.get("complemento").getAsString());

            return cliente;

        } catch (IOException | InterruptedException erro) {
            System.out.println("Erro ao consultar ViaCEP: " + erro.getMessage());

            if (erro instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }

            return null;
        }
    }
}