import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class ModernGetRequest {

    // İstek yapılacak hedef URL
    private static final String TARGET_URL = "https://fakestoreapi.com/products";

    public static void main(String[] args) {
        // 1. HttpClient İstemcisini Oluşturma
        // Builder deseni ile istemciyi yapılandırıyoruz (timeout, yönlendirme vb. ayarları)
        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_2) // HTTP/2 kullanmayı tercih et
                .followRedirects(HttpClient.Redirect.NORMAL) // Normal yönlendirmeleri takip et
                .connectTimeout(Duration.ofSeconds(5)) // 5 saniye zaman aşımı
                .build();

        // 2. HttpRequest İstek Nesnesini Oluşturma
        // URI (Uniform Resource Identifier) nesnesini kullanarak hedefi belirtiyoruz
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(TARGET_URL))
                .GET() // Bu isteğin bir GET isteği olduğunu belirtir
                .header("Accept", "application/json") // Cevabı JSON formatında beklediğimizi belirtiyoruz (isteğe bağlı ama iyi pratik)
                .build();

        try {
            // 3. İsteği Gönderme ve Cevabı Alma (Eşzamanlı - Synchronous)
            // Cevabın gövdesini (body) String olarak istiyoruz.
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // 4. Cevabın İşlenmesi
            int statusCode = response.statusCode();
            System.out.println("Gelen Cevap Kodu: " + statusCode);

            if (statusCode == 200) {
                System.out.println("\n--- API Cevabı ---");
                // Cevap gövdesi (JSON verisi)
                System.out.println(response.body());
            } else {
                System.out.println("GET isteği başarısız oldu. Durum Kodu: " + statusCode);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}