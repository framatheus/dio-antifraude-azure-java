import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;

public class ValidadorDocumentos {

    // Substitua pelas credenciais do seu recurso "Document Intelligence" no Azure
    private static final String AZURE_KEY = "INSIRA SUA CHAVE AQUI";
    private static final String AZURE_ENDPOINT = "INSIRA SEU ENDPOINT AQUI"; 
    
    // Usando o modelo pré-construído de faturas (invoices)
    private static final String API_URL = AZURE_ENDPOINT + "/documentModels/prebuilt-invoice:analyze?api-version=2023-07-31";

    public static void main(String[] args) {
        try {
            // 1. Carrega o documento suspeito (PDF, JPG ou PNG)
            Path caminhoDoc = Path.of("documento-suspeito.jpg");
            byte[] arquivoBytes = Files.readAllBytes(caminhoDoc);
            System.out.println("Enviando documento para análise de fraude...\n");

            // 2. Configura o cliente HTTP do Java 21
            HttpClient client = HttpClient.newHttpClient();
            
            // 3. Monta a requisição enviando o arquivo em formato binário (octet-stream)
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL))
                    .header("Content-Type", "application/octet-stream")
                    .header("Ocp-Apim-Subscription-Key", AZURE_KEY)
                    .POST(HttpRequest.BodyPublishers.ofByteArray(arquivoBytes))
                    .build();

            // 4. Dispara a requisição
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // 5. Lógica de Validação Antifraude (Exemplo de Tratamento)
            if (response.statusCode() == 202) {
                System.out.println("Documento recebido pelo Azure com sucesso!");
                System.out.println("URL para consultar o resultado detalhado (Operation-Location):");
                System.out.println(response.headers().firstValue("Operation-Location").orElse("Não encontrado"));
                
                System.out.println("\n[Módulo Antifraude ativado]");
                System.out.println("Aguardando processamento assíncrono para verificar 'Confidence Scores'.");
                System.out.println("Regra de negócio: Scores abaixo de 0.80 (80%) exigirão revisão humana obrigatória.");
            } else {
                System.out.println("Falha ao analisar documento: Erro " + response.statusCode());
                System.out.println(response.body());
            }

        } catch (Exception e) {
            System.out.println("Erro na execução do sistema:");
            e.printStackTrace();
        }
    }
}