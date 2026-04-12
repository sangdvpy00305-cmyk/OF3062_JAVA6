package lab5.java6.lab5.client;

import java.nio.charset.StandardCharsets;

public class RestClient {
    static String host = "http://localhost:8080/firebase";

    private static void getAll() throws Exception {
        var url = host + "/students.json";
        var connection = HttpClient.openConnection("GET", url);
        var response = HttpClient.readData(connection);
        System.out.println("GET ALL -> " + HttpClient.asText(response));
    }

    private static void getByKey(String key) throws Exception {
        var url = host + "/students/" + key + ".json";
        var connection = HttpClient.openConnection("GET", url);
        var response = HttpClient.readData(connection);
        System.out.println("GET BY KEY -> " + HttpClient.asText(response));
    }

    private static void post() throws Exception {
        var url = host + "/students.json";
        var data = """
                {"id":"SV999","name":"Nguyen Van A","mark":7.5,"gender":true}
                """.getBytes(StandardCharsets.UTF_8);
        var connection = HttpClient.openConnection("POST", url);
        var response = HttpClient.writeData(connection, data);
        System.out.println("POST -> " + HttpClient.asText(response));
    }

    private static void put(String key) throws Exception {
        var url = host + "/students/" + key + ".json";
        var data = """
                {"id":"SV999","name":"Nguyen Van A Updated","mark":8.6,"gender":true}
                """.getBytes(StandardCharsets.UTF_8);
        var connection = HttpClient.openConnection("PUT", url);
        var response = HttpClient.writeData(connection, data);
        System.out.println("PUT -> " + HttpClient.asText(response));
    }

    private static void delete(String key) throws Exception {
        var url = host + "/students/" + key + ".json";
        var connection = HttpClient.openConnection("DELETE", url);
        var response = HttpClient.readData(connection);
        System.out.println("DELETE -> " + HttpClient.asText(response));
    }

    public static void main(String[] args) throws Exception {
        getAll();
        post();
        getAll();
        var sampleKey = "key_1001";
        getByKey(sampleKey);
        put(sampleKey);
        delete(sampleKey);
        getAll();
    }
}
