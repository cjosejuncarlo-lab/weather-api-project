import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import javax.swing.*;
import java.net.http.*;
import java.net.URI;


import java.util.*;
public class CityWeather {

    public static void main(String[] args)throws Exception{
        Scanner input = new Scanner(System.in);
        String city ;
        System.out.print("Enter City:");
        city= input.nextLine();
        String safeCity = java.net.URLEncoder.encode(city,java.nio.charset.StandardCharsets.UTF_8);//for spaces
        String URL ="https://geocoding-api.open-meteo.com/v1/search?name="+safeCity+"&count=1";

        HttpClient waiter =HttpClient.newHttpClient();
        HttpRequest order =HttpRequest.newBuilder().uri(URI.create(URL)).build();
        HttpResponse<String> sender=waiter.send(order,HttpResponse.BodyHandlers.ofString());

        JsonNode data =new ObjectMapper().readTree(sender.body());
        if(data.get("results")==null){
            JOptionPane.showMessageDialog(null,"City not found:"+city);
            System.out.println("City not found:"+safeCity);
            return;
        }

        String cityName=data.get("results").get(0).get("name").asText();
        String countryCode=data.get("results").get(0).get("country_code").asText();
        double lat=data.get("results").get(0).get("latitude").asDouble();
        double lon=data.get("results").get(0).get("longitude").asDouble();



        String weatherUrl = "https://api.open-meteo.com/v1/forecast?latitude=" + lat + "&longitude=" + lon + "&current_weather=true";
        HttpClient waiterWeather =HttpClient.newHttpClient();
        HttpRequest orderWeather  =HttpRequest.newBuilder().uri(URI.create(weatherUrl)).build();
        HttpResponse<String> senderWeather =waiterWeather.send(orderWeather,HttpResponse.BodyHandlers.ofString());
        JsonNode dataWeather =new ObjectMapper().readTree(senderWeather.body());
        double temp =dataWeather.get("current_weather").get("temperature").asDouble();
        double wind =dataWeather.get("current_weather").get("windspeed").asDouble();




        System.out.println(cityName + ": " + temp + " C ,"+countryCode +",wind  "+wind+"km/h");
        System.out.println();


    }

    public static String lastCountryCode="";




    public  static String getWeather(String city){

     try{
         lastCountryCode="";
         String safeCity = java.net.URLEncoder.encode(city,java.nio.charset.StandardCharsets.UTF_8);//for spaces
         String URL ="https://geocoding-api.open-meteo.com/v1/search?name="+safeCity+"&count=1";

         HttpClient waiter =HttpClient.newHttpClient();
         HttpRequest order =HttpRequest.newBuilder().uri(URI.create(URL)).build();
         HttpResponse<String> sender=waiter.send(order,HttpResponse.BodyHandlers.ofString());

         JsonNode data = new ObjectMapper().readTree(sender.body());
         if(data.get("results")==null){
             JOptionPane.showMessageDialog(null,"City not found:"+city);

             return "city not found" + city ;
         }
         String cityName=data.get("results").get(0).get("name").asText();
         double lat=data.get("results").get(0).get("latitude").asDouble();
         double lon=data.get("results").get(0).get("longitude").asDouble();
         String code =data.get("results").get(0).get("country_code").asText();
         lastCountryCode=code;
         String countryInfo = countryAPI.GetCountry(code);

         String weatherUrl = "https://api.open-meteo.com/v1/forecast?latitude=" + lat + "&longitude=" + lon + "&current_weather=true";
         HttpClient waiterWeather =HttpClient.newHttpClient();
         HttpRequest orderWeather  =HttpRequest.newBuilder().uri(URI.create(weatherUrl)).build();
         HttpResponse<String> senderWeather =waiterWeather.send(orderWeather,HttpResponse.BodyHandlers.ofString());
         JsonNode dataWeather =new ObjectMapper().readTree(senderWeather.body());
         double temp =dataWeather.get("current_weather").get("temperature").asDouble();
         double wind = dataWeather.get("current_weather").get("windspeed").asDouble();


         WeatherDB.createTable();
         WeatherDB.saveWeather(cityName,temp,wind);


       return "<html>" + cityName +": "+temp+"C <br>"+countryInfo+"</html>";


     } catch (Exception e) {
       return "error:"+e.getMessage();
     }



    }
}
