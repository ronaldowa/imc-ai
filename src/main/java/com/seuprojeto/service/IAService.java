package com.seuprojeto.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class IAService {

    private final String apiKey;

    public IAService(String apiKey) {
        this.apiKey = apiKey;
    }

    public String gerarRelatorio(double peso, double altura, double imc, String classificacao) {

        try {

            // 🔥 PROMPT PROFISSIONAL (do seu código antigo melhorado)
            String prompt = String.format(
                    "Aja como um nutricionista profissional e consultor financeiro alimentar. " +
                            "Analise os dados: Peso: %.2f kg, Altura: %.2f m, IMC: %.2f, Classificação: %s. " +

                            "Crie um relatório completo contendo:\n" +
                            "1. Diagnóstico detalhado do estado físico.\n" +
                            "2. Riscos associados à condição.\n" +
                            "3. Plano de ação para melhoria.\n" +
                            "4. Meta de peso ideal.\n" +
                            "5. Cardápio semanal (café, almoço, jantar e lanches).\n" +
                            "6. Alimentos acessíveis no Brasil.\n" +
                            "7. Custo médio diário e semanal.\n" +
                            "8. Alternativas mais baratas.\n" +
                            "9. Organize de forma prática e clara.",

                    peso, altura, imc, classificacao);

            // 🔥 ESCAPE JSON (ESSENCIAL)
            String promptEscapado = escaparJson(prompt);

            String json = "{ \"model\": \"gpt-4.1-mini\", \"messages\": [" +
                    "{\"role\":\"user\",\"content\":\"" + promptEscapado + "\"}" +
                    "]}";

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.openai.com/v1/chat/completions"))
                    .header("Authorization", "Bearer " + apiKey)
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpClient client = HttpClient.newHttpClient();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            return formatarResposta(response.body());

        } catch (Exception e) {
            return "Erro IA: " + e.getMessage();
        }
    }

    // 🔥 ESCAPE JSON
    private String escaparJson(String texto) {
        return texto
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "");
    }

    // 🔥 MELHORAR SAÍDA (semi-clean)
    private String formatarResposta(String json) {

        try {
            String marcador = "\"content\":\"";
            int start = json.indexOf(marcador);

            if (start == -1)
                return json;

            start += marcador.length();

            StringBuilder conteudo = new StringBuilder();

            boolean escape = false;

            for (int i = start; i < json.length(); i++) {
                char c = json.charAt(i);

                if (escape) {
                    conteudo.append(c);
                    escape = false;
                    continue;
                }

                if (c == '\\') {
                    escape = true;
                    conteudo.append(c);
                    continue;
                }

                if (c == '"') {
                    break; // fim correto
                }

                conteudo.append(c);
            }

            return "\n=== RELATÓRIO PROFISSIONAL (IA) ===\n\n"
                    + conteudo.toString()
                            .replace("\\n", "\n")
                            .replace("\\\"", "\"")
                            .replace("\\\\", "\\");

        } catch (Exception e) {
            return json;
        }
    }
}