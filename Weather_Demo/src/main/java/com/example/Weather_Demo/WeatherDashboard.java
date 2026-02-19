package com.example.Weather_Demo;
import java.util.Scanner;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class WeatherDashboard {

    private static final String API_KEY = "fa74ea437f6f57368e3719857c6fad14";

    public static void main(String[] args) throws Exception {
        //creating a scanner object to read input from the user in console
        Scanner scanner = new Scanner(System.in);

        //creating a RestTemplate object to send HTTP requests
        RestTemplate restTemplate = new RestTemplate();

        //creating an ObjectMapper object to parse JSON responses into Java objects
        ObjectMapper mapper = new ObjectMapper();

        String[] cities = {"St.Louis", "Alaska", "Texas"};

        //loop to continious ask the user for their input
        while (true) {
            System.out.println("Welcome to Nilima's Weather Dashboard.");

            //Displaying all the cities options with numbers
            for (int i = 0; i < cities.length; i++) {
                System.out.println((i + 1) + "." + cities[i]);
            }

            System.out.print("Please select a city from the list given above:");
            //reading user's input and storing it in choice variable
            int choice = scanner.nextInt();
            scanner.nextLine();

            // checking if user choice is valid (between 1 and the number of cities)
            if (choice >= 1 && choice <= cities.length) {

                //getting the city name based on user choice
                String city = cities[choice - 1];

                //building the API url for the selected city
                String url = "https://api.openweathermap.org/data/2.5/weather?q=" + city
                        + "&units=metric&appid=" + API_KEY;

                try {
                    //sending a GET request to the API and storing the response as string
                    String response = restTemplate.getForObject(url, String.class);

                    //parsing the JSON response into a JsonNode object
                    JsonNode root = mapper.readTree(response);

                    //extracting temperature, from the "main" object
                    double temp = root.path("main").path("temp").asDouble();

                    //extracting weather description from the first element of the "weather" array
                    String description = root.path("weather").get(0).path("description").asText();

                    //extracting humidity from the "main" object
                    int humidity = root.path("main").path("humidity").asInt();

                    System.out.println("\nThe current weather in " + city + ":");
                    System.out.println("Temperature is: " + temp + " °C");
                    System.out.println("Description is: " + description);
                    System.out.println("Humidity is: " + humidity + "%\n");

                    System.out.println("Thank you for using my weather app.");
                    break;

                } catch (Exception e) {
                    System.out.println("Error fetching weather for " + city);
                    break;
                }

            } else {
                System.out.println("Please enter 1, 2, or 3 only.\n");
            }
        }
        scanner.close();
    }
}
