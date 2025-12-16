import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Main {
    private static final String API_KEY = "8a9aebab71f6360d75104579";
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/pair/";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Gson gson = new Gson();
        HttpClient client = HttpClient.newHttpClient();

        while (true) {
            System.out.println("\n************************************************");
            System.out.println("      CONVERSOR DE MOEDAS (CURRENCY CONVERTER)    ");
            System.out.println("************************************************");
            System.out.println("1) USD (Dólar)  => ARS (Peso Argentino)");
            System.out.println("2) ARS (Peso)   => USD (Dólar)");
            System.out.println("3) USD (Dólar)  => BRL (Real Brasileiro)");
            System.out.println("4) BRL (Real)   => USD (Dólar)");
            System.out.println("5) USD (Dólar)  => COP (Peso Colombiano)");
            System.out.println("6) COP (Peso)   => USD (Dólar)");
            System.out.println("7) Sair / Exit");
            System.out.print("Escolha uma opção válida: ");

            int option = scanner.nextInt();
            if (option == 7) break;

            String baseCode = "", targetCode = "";

            switch (option) {
                case 1 -> { baseCode = "USD"; targetCode = "ARS"; }
                case 2 -> { baseCode = "ARS"; targetCode = "USD"; }
                case 3 -> { baseCode = "USD"; targetCode = "BRL"; }
                case 4 -> { baseCode = "BRL"; targetCode = "USD"; }
                case 5 -> { baseCode = "USD"; targetCode = "COP"; }
                case 6 -> { baseCode = "COP"; targetCode = "USD"; }
                default -> {
                    System.out.println("Opção inválida / Invalid option.");
                    continue;
                }
            }

            System.out.print("Digite o valor para converter: ");
            double amount = scanner.nextDouble();

            try {
                String url = BASE_URL + baseCode + "/" + targetCode + "/" + amount;

                HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).build();
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                ExchangeResponse exchange = gson.fromJson(response.body(), ExchangeResponse.class);

                System.out.printf("Valor convertido: %.2f %s%n", exchange.conversionResult(), targetCode);

            } catch (Exception e) {
                System.out.println("Erro na conexão: " + e.getMessage());
            }
        }
        System.out.println("Programa encerrado.");
    }
}

record ExchangeResponse(@SerializedName("conversion_result") double conversionResult) {}

//API TOKEN - 8a9aebab71f6360d75104579
