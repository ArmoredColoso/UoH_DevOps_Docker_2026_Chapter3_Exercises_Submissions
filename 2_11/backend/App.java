// Imports Java's built-in tools for creating a basic web server and handling network streams
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class App {

    // Data model representing a single media thumbnail card
    static class MediaItem {
        String title;
        String category;
        String mediaUrl;

        // Constructor: initializes title, category, and media URL for a new MediaItem
        public MediaItem(String title, String category, String mediaUrl) {
            this.title = title;
            this.category = category;
            this.mediaUrl = mediaUrl;
        }
    }

    // "throws IOException" propagates network errors if port 8080 cannot be bound
    public static void main(String[] args) throws IOException {
        
        // 1. Initialize an ArrayList containing the media items
        ArrayList<MediaItem> items = new ArrayList<>();
        items.add(new MediaItem("Magnetic Skates", "Cartoon", "/media/Magnetic_Skates.mp4"));
        items.add(new MediaItem("Carl gets down", "Cartoon", "/media/Carl_Gets_Down.mp4"));
        items.add(new MediaItem("Madam Saber", "Reality", "/media/Madam_Saber.mp4"));
        items.add(new MediaItem("Avatar Aang", "Cartoon", "/media/Avatar_Aang.mp4"));
        items.add(new MediaItem("Kim Possible", "Cartoon", "/media/Kim_Possible.mp4"));
        items.add(new MediaItem("Goofy", "Cartoon", "/media/Goofy.mp4"));

        // 2. Create an HTTP server listening on port 8080 inside the container
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // 3. Register the "/api/media" endpoint handler
        // "exchange" encapsulates the incoming HTTP request and outgoing response
        server.createContext("/api/media", exchange -> {
            
            // Serialize the ArrayList into a JSON array string
            // Output format: [{"title":"Magnetic Skates","category":"Cartoon","mediaUrl":"..."}, ...]
            StringBuilder json = new StringBuilder("[");
            for (int i = 0; i < items.size(); i++) {
                MediaItem item = items.get(i);
                
                // Format a single MediaItem into a JSON object
                json.append(String.format(
                    "{\"title\":\"%s\",\"category\":\"%s\",\"mediaUrl\":\"%s\"}",
                    item.title, item.category, item.mediaUrl
                ));
                
                // Append a comma between elements, omitting it after the last element
                if (i < items.size() - 1) {
                    json.append(",");
                }
            }
            json.append("]");

            // Encode the JSON string into UTF-8 bytes for network transmission
            byte[] responseBytes = json.toString().getBytes(StandardCharsets.UTF_8);

            // Set response headers for JSON content and cross-origin access
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            
            // Send HTTP 200 OK status with the exact payload length
            exchange.sendResponseHeaders(200, responseBytes.length);

            // Write the JSON payload to the response stream and close it automatically
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(responseBytes);
            }
        });

        // Log server startup and begin listening for incoming requests
        System.out.println("Java server running on port 8080...");
        server.start();
    }
}
