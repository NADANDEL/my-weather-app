package org.example;

import java.util.Scanner;

/**
 * Main application class for the Weather App
 */
public class WeatherApp {
    private WeatherService weatherService;

    public WeatherApp() {
        this.weatherService = new WeatherService();
    }

    /**
     * Starts the weather application
     */
    public void start() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Java Weather App ===");

        while (true) {
            System.out.print("\nEnter city name (or 'quit' to exit): ");
            String cityName = scanner.nextLine().trim();

            if (cityName.equalsIgnoreCase("quit")) {
                System.out.println("Goodbye!");
                break;
            }

            if (cityName.isEmpty()) {
                System.out.println("Please enter a valid city name.");
                continue;
            }

            try {
                // Fetch weather data
                WeatherData weatherData = weatherService.getWeatherData(cityName);

                // Display weather information
                displayWeather(weatherData);

            } catch (WeatherService.WeatherServiceException e) {
                System.out.println("Error: " + e.getMessage());
                System.out.println("Please check the city name and try again.");
            }
        }

        scanner.close();
    }

    /**
     * Displays weather information in a formatted way
     * @param weatherData The weather data to display
     */
    private void displayWeather(WeatherData weatherData) {
        System.out.println("\n=== Weather in " + weatherData.getName() + ", " +
                weatherData.getSys().getCountry() + " ===");

        System.out.printf("Temperature: %.1f°C (Feels like: %.1f°C)%n",
                weatherData.getMain().getTemp(),
                weatherData.getMain().getFeelsLike());

        System.out.printf("Min/Max: %.1f°C / %.1f°C%n",
                weatherData.getMain().getTempMin(),
                weatherData.getMain().getTempMax());

        System.out.printf("Humidity: %d%%%n", weatherData.getMain().getHumidity());
        System.out.printf("Pressure: %d hPa%n", weatherData.getMain().getPressure());
        System.out.printf("Wind: %.1f m/s, %d°%n",
                weatherData.getWind().getSpeed(),
                weatherData.getWind().getDeg());

        if (weatherData.getWeather() != null && weatherData.getWeather().length > 0) {
            System.out.println("Conditions: " + weatherData.getWeather()[0].getMain());
            System.out.println("Description: " + weatherData.getWeather()[0].getDescription());
        }
    }

    /**
     * Main method to start the application
     */
    public static void main(String[] args) {
        WeatherApp app = new WeatherApp();
        app.start();
    }
}