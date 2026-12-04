package com.weather;

// Stores current weather and 7-day forecast information
public class WeatherData {

    private String city;
    private double temperature;
    private double minTemperature;
    private double maxTemperature;
    private int humidity;
    private double windSpeed;
    private String weatherCondition;

    // Forecast details
    private String[] forecastDates;
    private double[] forecastMin;
    private double[] forecastMax;
    private int[] forecastCodes;

    // Constructor
    public WeatherData(String city, double temperature,
            double minTemperature, double maxTemperature,
            int humidity, double windSpeed,
            String weatherCondition,
            String[] forecastDates,
            double[] forecastMin,
            double[] forecastMax,
            int[] forecastCodes) {

        this.city = city;
        this.temperature = temperature;
        this.minTemperature = minTemperature;
        this.maxTemperature = maxTemperature;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
        this.weatherCondition = weatherCondition;

        this.forecastDates = forecastDates;
        this.forecastMin = forecastMin;
        this.forecastMax = forecastMax;
        this.forecastCodes = forecastCodes;
    }

    // Current weather getters
    public String getCity() {
        return city;
    }

    public double getTemperature() {
        return temperature;
    }

    public double getMinTemperature() {
        return minTemperature;
    }

    public double getMaxTemperature() {
        return maxTemperature;
    }

    public int getHumidity() {
        return humidity;
    }

    public double getWindSpeed() {
        return windSpeed;
    }

    public String getWeatherCondition() {
        return weatherCondition;
    }

    // Forecast getter
    public String[] getForecastDates() {
        return forecastDates;
    }

    public double[] getForecastMin() {
        return forecastMin;
    }

    public double[] getForecastMax() {
        return forecastMax;
    }

    public int[] getForecastCodes() {
        return forecastCodes;
    }
}