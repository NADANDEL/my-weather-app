package org.example;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import com.google.gson.Gson;

/**
 * Service class for fetching weather data from OpenWeatherMap API
 */
public class WeatherService {
    private static final String API_KEY = "ffa05f03f3f4bc5131179f70fa3b9b30"; // Replace with your API key
    private static final String API_URL = "https://api.openweathermap.org/data/2.5/weather?q=%s&appid=%s&units=metric";

    private Gson gson;

    public WeatherService() {
        this.gson = new Gson();
    }

    /**
     * Fetches weather data for a given city
     * @param cityName The name of the city to get weather for
     * @return WeatherData object containing the weather information
     * @throws WeatherServiceException if there's an error fetching data
     */
    public WeatherData getWeatherData(String cityName) throws WeatherServiceException {
        try {
            // Build the API URL
            String formattedUrl = String.format(API_URL, cityName.replace(" ", "%20"), API_KEY);
            URL url = new URL(formattedUrl);

            // Create HTTP connection
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);

            // Check response code
            int responseCode = connection.getResponseCode();
            if (responseCode != 200) {
                throw new WeatherServiceException("Failed to fetch weather data. Response code: " + responseCode);
            }

            // Read response
            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            // Parse JSON response to WeatherData object
            return gson.fromJson(response.toString(), WeatherData.class);

        } catch (Exception e) {
            throw new WeatherServiceException("Error fetching weather data: " + e.getMessage(), e);
        }
    }

    /**
     * Custom exception for weather service errors
     */
    public static class WeatherServiceException extends Exception {
        public WeatherServiceException(String message) {
            super(message);
        }

        public WeatherServiceException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}