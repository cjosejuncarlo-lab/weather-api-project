import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.net.http.*;
import java.net.URI;
public class geoCodingAPI {

    public static void main(String[] args)throws  Exception{
        String URL = "https://geocoding-api.open-meteo.com/v1/search?name=Iloilo&count=1";
HttpClient waiter = HttpClient.newHttpClient();
HttpRequest order = HttpRequest.newBuilder().uri(URI.create(URL)).build();
HttpResponse<String> sender =waiter.send(order,HttpResponse.BodyHandlers.ofString());
JsonNode JSON = new ObjectMapper().readTree(sender.body());
double lat=JSON.get("results").get(0).get("latitude").asDouble();
        double lon=JSON.get("results").get(0).get("longitude").asDouble();
        System.out.println(lat+" "+lon);
        System.out.println(lat);
        System.out.println(lon);
        System.out.println(sender.body());


    }

}
