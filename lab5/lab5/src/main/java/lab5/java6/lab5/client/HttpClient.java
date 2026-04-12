package lab5.java6.lab5.client;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class HttpClient {
    public static HttpURLConnection openConnection(String method, String url) throws IOException {
        var connection = (HttpURLConnection) new URL(url).openConnection();
        connection.setRequestMethod(method);
        connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
        connection.setRequestProperty("Accept", "application/json");
        connection.setConnectTimeout(10000);
        connection.setReadTimeout(10000);
        connection.setDoInput(true);
        connection.setDoOutput("POST".equals(method) || "PUT".equals(method));
        return connection;
    }

    public static byte[] readData(HttpURLConnection connection) throws IOException {
        try {
            var status = connection.getResponseCode();
            InputStream inputStream = status >= 400 ? connection.getErrorStream() : connection.getInputStream();
            if (inputStream == null) {
                return new byte[0];
            }
            try (inputStream; var output = new ByteArrayOutputStream()) {
                var buffer = new byte[4096];
                int length;
                while ((length = inputStream.read(buffer)) != -1) {
                    output.write(buffer, 0, length);
                }
                return output.toByteArray();
            }
        } finally {
            connection.disconnect();
        }
    }

    public static byte[] writeData(HttpURLConnection connection, byte[] data) throws IOException {
        try (OutputStream output = connection.getOutputStream()) {
            output.write(data);
            output.flush();
        }
        return readData(connection);
    }

    public static String asText(byte[] bytes) {
        return new String(bytes, StandardCharsets.UTF_8);
    }
}
