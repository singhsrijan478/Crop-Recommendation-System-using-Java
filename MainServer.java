import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URI;

public class MainServer {

    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/recommend", new MyHandler());
        server.setExecutor(null);

        System.out.println("Server started at http://localhost:8080");
        server.start();
    }

    static class MyHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {

            URI requestURI = exchange.getRequestURI();
            String query = requestURI.getQuery();

            String city = "";
            String soil = "";

            if (query != null) {
                String[] params = query.split("&");
                for (String param : params) {
                    String[] keyValue = param.split("=");

                    if (keyValue[0].equals("city")) {
                        city = keyValue[1];
                    }
                    if (keyValue[0].equals("soil")) {
                        soil = keyValue[1];
                    }
                }
            }

            double[] weather = WeatherService.getWeather(city);

            String response;

            if (weather != null) {
                double temp = weather[0];
                double humidity = weather[1];

                String crop = CropRecommendation.recommend(temp, humidity, soil);

                response = "{ \"city\": \"" + city + "\", " +
                        "\"temperature\": " + temp + ", " +
                        "\"humidity\": " + humidity + ", " +
                        "\"crop\": \"" + crop + "\" }";
            } else {
                response = "{ \"error\": \"Weather fetch failed\" }";
            }

            // ✅ CORS FIX
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");

            exchange.sendResponseHeaders(200, response.length());
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }
    }
}   