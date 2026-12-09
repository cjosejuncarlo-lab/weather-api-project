import java.nio.charset.StandardCharsets;
import java.sql.*;
import java.net.http.*;
import java.net.URI;
import java.util.Scanner;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import javax.swing.*;

public class countryAPI {
    public static void main(String[] args) throws Exception{
        Scanner input=new Scanner(System.in);
        String country;
        System.out.print("enter country Code:");
        country=input.nextLine();
        String safeCountry=java.net.URLEncoder.encode(country, StandardCharsets.UTF_8);
        String URL="https://api.restcountries.com/countries/v5/codes.alpha_2/"+safeCountry;
        HttpClient waiter =HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NORMAL).build();
        // String key=System.getenv("rc_live_demo"); secrets
         String key=System.getenv("COUNTRY_KEY");
        if (key == null) {
            System.out.println("No key found. Set COUNTRY_KEY first.");
            return;
        }
        //String key="rc_live_demo";
        HttpRequest order = HttpRequest.newBuilder().uri(URI.create(URL)).header("Authorization","Bearer "+key).build();
        HttpResponse<String> sender =waiter.send(order,HttpResponse.BodyHandlers.ofString());
      JsonNode json =new ObjectMapper().readTree(sender.body());
      String name = json.get("data").get("objects").get(0).get("names").get("common").asText();
      long population =json.get("data").get("objects").get(0).get("population").asLong();
      String capital = json.get("data").get("objects").get(0).get("capitals").get(0).get("name").asText();
        System.out.println(sender.body());
        System.out.println(name);
        System.out.println(name+" has "+ population+" people");
        System.out.println("CAPITAL "+capital);

       // System.out.println(sender.body());

        System.out.println(getFlag(country));




    }


    public  static String GetCountry(String country){
        try{
            String key=System.getenv("COUNTRY_KEY");
            if(key==null){
                return  "no key found";
            }
            String safeCountry=java.net.URLEncoder.encode(country,StandardCharsets.UTF_8);
            String URL="https://api.restcountries.com/countries/v5/codes.alpha_2/"+safeCountry;
            HttpClient waiter =HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NORMAL).build();
            HttpRequest order =HttpRequest.newBuilder().uri(URI.create(URL)).header("Authorization","Bearer "+key).build();
            HttpResponse<String> sender=waiter.send(order,HttpResponse.BodyHandlers.ofString());
            JsonNode json =new ObjectMapper().readTree(sender.body());
            if(json.get("data")==null){
                return "COUNTRY NOT FOUND TRY AGAIN";
            }
            JsonNode first=json.get("data").get("objects").get(0);
            String name =first.get("names").get("common").asText();
            long population =first.get("population").asLong();
            String capital = first.get("capitals").get(0).get("name").asText();

            return name+" "+population+" people, capital "+capital;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String getFlag(String code){

        try{
            String key = System.getenv("COUNTRY_KEY");
            if(key==null){

                return null;
            }
              String URL="https://api.restcountries.com/countries/v5/codes.alpha_2/"+java.net.URLEncoder.encode(code,StandardCharsets.UTF_8);
             HttpClient waiter = HttpClient.newHttpClient();
             HttpRequest order = HttpRequest.newBuilder().uri(URI.create(URL)).header("Authorization","Bearer "+key).build();
             HttpResponse<String> sender = waiter.send(order,HttpResponse.BodyHandlers.ofString());
             JsonNode json = new ObjectMapper().readTree(sender.body());
             if(json.get("data")==null){
                 return null;
             }
               return json.get("data").get("objects").get(0).get("flag").get("url_png").asText();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"nigga"+e.getMessage());
            return null;
        }

    }


  /*  public static String getCountry(String country){
        try{
        String safeCountry=java.net.URLEncoder.encode(country, StandardCharsets.UTF_8);
        String URL="https://restcountries.com/v3.1/alpha/"+safeCountry;
      HttpClient waiter =HttpClient.newHttpClient();
      HttpRequest order = HttpRequest.newBuilder().uri(URI.create(URL)).build();
     HttpResponse<String> sender =waiter.send(order,HttpResponse.BodyHandlers.ofString());
      JsonNode countryData =new ObjectMapper().readTree(sender.body());

    } catch (Exception e) {
            return "error:"+e.getMessage();
        }*/
}
