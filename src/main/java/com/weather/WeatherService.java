package com.weather;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.io.IOException;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

// Handles communication with the weather API
public class WeatherService {

    private final HttpClient client = HttpClient.newHttpClient();

    // Fetches weather information for a city
    public WeatherData getWeather(String city)
            throws IOException, InterruptedException {

        // Step 1: Get city coordinates
        String encodedCity = URLEncoder.encode(
                city, StandardCharsets.UTF_8);

        String geoUrl = "https://geocoding-api.open-meteo.com/v1/search"
                + "?name=" + encodedCity
                + "&count=1&language=en&format=json";

        HttpRequest geoRequest = HttpRequest.newBuilder()
                .uri(URI.create(geoUrl))
                .GET()
                .build();

        HttpResponse<String> geoResponse = client.send(
                geoRequest, HttpResponse.BodyHandlers.ofString());

        JsonObject geoData = JsonParser.parseString(
                geoResponse.body()).getAsJsonObject();

        if (!geoData.has("results")
                || geoData.getAsJsonArray("results").isEmpty()) {
            throw new IOException("City not found!");
        }

        JsonObject location = geoData.getAsJsonArray(
                "results").get(0).getAsJsonObject();

        double latitude = location.get("latitude").getAsDouble();
        double longitude = location.get("longitude").getAsDouble();

        String cityName = location.get("name").getAsString();

        // Step 2: Request current weather and 7-day forecast
        String weatherUrl = "https://api.open-meteo.com/v1/forecast"
                + "?latitude=" + latitude
                + "&longitude=" + longitude
                + "&current=temperature_2m,relative_humidity_2m,"
                + "weather_code,wind_speed_10m"
                + "&daily=temperature_2m_max,temperature_2m_min,weather_code"
                + "&forecast_days=7"
                + "&timezone=auto";

        HttpRequest weatherRequest = HttpRequest.newBuilder()
                .uri(URI.create(weatherUrl))
                .GET()
                .build();

        HttpResponse<String> weatherResponse = client.send(
                weatherRequest, HttpResponse.BodyHandlers.ofString());

        JsonObject weatherData = JsonParser.parseString(
                weatherResponse.body()).getAsJsonObject();

        // Step 3: Extract current weather
        JsonObject current = weatherData.getAsJsonObject("current");
        JsonObject daily = weatherData.getAsJsonObject("daily");

        double temperature = current.get(
                "temperature_2m").getAsDouble();

        int humidity = current.get(
                "relative_humidity_2m").getAsInt();

        double windSpeed = current.get(
                "wind_speed_10m").getAsDouble();

        int weatherCode = current.get(
                "weather_code").getAsInt();

        double maxTemp = daily.getAsJsonArray(
                "temperature_2m_max").get(0).getAsDouble();

        double minTemp = daily.getAsJsonArray(
                "temperature_2m_min").get(0).getAsDouble();

        String condition = getWeatherCondition(weatherCode);

        // Step 4: Extract 7-day forecast
        JsonArray dates = daily.getAsJsonArray("time");
        JsonArray minValues = daily.getAsJsonArray("temperature_2m_min");
        JsonArray maxValues = daily.getAsJsonArray("temperature_2m_max");
        JsonArray codes = daily.getAsJsonArray("weather_code");

        String[] forecastDates = new String[7];
        double[] forecastMin = new double[7];
        double[] forecastMax = new double[7];
        int[] forecastCodes = new int[7];

        for (int i = 0; i < 7; i++) {

            forecastDates[i] = dates.get(i).getAsString();

            forecastMin[i] = minValues.get(i).getAsDouble();

            forecastMax[i] = maxValues.get(i).getAsDouble();

            forecastCodes[i] = codes.get(i).getAsInt();
        }

        // Step 5: Return complete weather information
        return new WeatherData(
                cityName,
                temperature,
                minTemp,
                maxTemp,
                humidity,
                windSpeed,
                condition,
                forecastDates,
                forecastMin,
                forecastMax,
                forecastCodes
        );
    }

    // Converts weather codes into readable conditions
    public String getWeatherCondition(int code) {

        if (code == 0)
            return "Clear Sky";
        else if (code <= 3)
            return "Partly Cloudy";
        else if (code == 45 || code == 48)
            return "Foggy";
        else if (code >= 51 && code <= 67)
            return "Drizzle / Rain";
        else if (code >= 71 && code <= 77)
            return "Snow";
        else if (code >= 80 && code <= 82)
            return "Rain Showers";
        else if (code >= 85 && code <= 86)
            return "Snow Showers";
        else if (code >= 95)
            return "Thunderstorm";
        else
            return "Unknown";
    }
}