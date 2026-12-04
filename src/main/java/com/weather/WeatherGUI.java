package com.weather;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class WeatherGUI extends JFrame {

    private static final long serialVersionUID = 1L;

    private WeatherData lastWeather;
    private JButton forecastButton;
    private JButton refreshButton;
    private JButton searchButton;

    private JTextField cityField;
    private JLabel weatherIconLabel;
    private JLabel cityLabel;
    private JLabel temperatureLabel;
    private JLabel conditionLabel;
    private JLabel minLabel;
    private JLabel maxLabel;
    private JLabel humidityLabel;
    private JLabel windLabel;
    private JLabel statusLabel;

    private WeatherService weatherService;

    // Light blue and white theme colors
    private final Color background = new Color(235, 247, 255);
    private final Color cardColor = Color.WHITE;
    private final Color blue = new Color(91, 184, 235);
    private final Color white = Color.WHITE;
    private final Color darkBlue = new Color(35, 72, 100);
    private final Color gray = new Color(100, 125, 145);

    public WeatherGUI() {

        weatherService = new WeatherService();

        setTitle("Weather Tracking Tool");
        setSize(700, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(background);
        mainPanel.setLayout(new BorderLayout(15, 15));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25));

        // Heading
        JLabel heading = new JLabel(
                "WEATHER TRACKING TOOL", JLabel.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(darkBlue);

        mainPanel.add(heading, BorderLayout.NORTH);

        // Center content
        JPanel contentPanel = new JPanel();
        contentPanel.setBackground(background);
        contentPanel.setLayout(new BoxLayout(
                contentPanel, BoxLayout.Y_AXIS));

        // City search panel
        JPanel searchPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 15));

        searchPanel.setBackground(background);

        cityField = new JTextField(18);
        cityField.setFont(new Font("Arial", Font.PLAIN, 15));
        cityField.setBackground(cardColor);
        cityField.setForeground(darkBlue);
        cityField.setCaretColor(darkBlue);
        cityField.setPreferredSize(new Dimension(220, 38));

        // Search button
        searchButton = new JButton("Search Weather");

        searchButton.setFont(new Font("Arial", Font.BOLD, 14));
        searchButton.setBackground(blue);
        searchButton.setForeground(darkBlue);
        searchButton.setFocusPainted(false);
        searchButton.setBorderPainted(false);
        searchButton.setOpaque(true);

        // Refresh button
        refreshButton = new JButton("Refresh");

        refreshButton.setFont(new Font("Arial", Font.BOLD, 14));
        refreshButton.setBackground(cardColor);
        refreshButton.setForeground(darkBlue);
        refreshButton.setFocusPainted(false);
        refreshButton.setOpaque(true);

        searchPanel.add(cityField);
        searchPanel.add(searchButton);
        searchPanel.add(refreshButton);

        contentPanel.add(searchPanel);

        // City name
        cityLabel = new JLabel(
                "Search for a city", JLabel.CENTER);

        cityLabel.setFont(new Font("Arial", Font.BOLD, 22));
        cityLabel.setForeground(darkBlue);
        cityLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        contentPanel.add(cityLabel);

        // Current weather icon
        weatherIconLabel = new JLabel("🌤️", JLabel.CENTER);

        weatherIconLabel.setFont(
                new Font("Segoe UI Emoji", Font.PLAIN, 38));

        weatherIconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        contentPanel.add(Box.createVerticalStrut(10));
        contentPanel.add(weatherIconLabel);

        // Temperature display
        temperatureLabel = new JLabel(
                "-- °C", JLabel.CENTER);

        temperatureLabel.setFont(
                new Font("Arial", Font.BOLD, 48));

        temperatureLabel.setForeground(blue);
        temperatureLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        contentPanel.add(Box.createVerticalStrut(10));
        contentPanel.add(temperatureLabel);

        // Weather condition
        conditionLabel = new JLabel(
                "Weather condition", JLabel.CENTER);

        conditionLabel.setFont(
                new Font("Arial", Font.PLAIN, 18));

        conditionLabel.setForeground(gray);
        conditionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        contentPanel.add(conditionLabel);

        contentPanel.add(Box.createVerticalStrut(25));

        // Weather details cards
        JPanel detailsPanel = new JPanel(
                new GridLayout(2, 2, 15, 15));

        detailsPanel.setBackground(background);

        minLabel = createCard(detailsPanel, "MINIMUM TEMPERATURE");
        maxLabel = createCard(detailsPanel, "MAXIMUM TEMPERATURE");
        humidityLabel = createCard(detailsPanel, "HUMIDITY");
        windLabel = createCard(detailsPanel, "WIND SPEED");

        contentPanel.add(detailsPanel);

        contentPanel.add(Box.createVerticalStrut(20));

        // Status message
        statusLabel = new JLabel(
                "Enter a city to check its weather.",
                JLabel.CENTER);

        statusLabel.setFont(
                new Font("Arial", Font.PLAIN, 13));

        statusLabel.setForeground(darkBlue);
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        contentPanel.add(statusLabel);

        // Seven-day forecast button
        forecastButton = new JButton("View 7-Day Forecast");

        forecastButton.setFont(new Font("Arial", Font.BOLD, 14));
        forecastButton.setBackground(blue);
        forecastButton.setForeground(darkBlue);
        forecastButton.setFocusPainted(false);
        forecastButton.setBorderPainted(false);
        forecastButton.setOpaque(true);
        forecastButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        forecastButton.setEnabled(false);

        contentPanel.add(Box.createVerticalStrut(15));
        contentPanel.add(forecastButton);

        // Button actions
        searchButton.addActionListener(e -> searchWeather());

        refreshButton.addActionListener(e -> refreshWeather());

        cityField.addActionListener(e -> searchWeather());

        forecastButton.addActionListener(e -> showForecast());

        mainPanel.add(contentPanel, BorderLayout.CENTER);

        add(mainPanel);

        setVisible(true);
    }

    // Creates a weather information card
    private JLabel createCard(JPanel panel, String title) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(cardColor);

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(210, 232, 245)),
                BorderFactory.createEmptyBorder(18, 10, 18, 10)));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 12));

        titleLabel.setForeground(gray);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel valueLabel = new JLabel("--");
        valueLabel.setFont(
                new Font("Arial", Font.BOLD, 20));

        valueLabel.setForeground(darkBlue);
        valueLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(12));
        card.add(valueLabel);

        panel.add(card);

        return valueLabel;
    }

    // Fetches weather information
    private void searchWeather() {

        String city = cityField.getText().trim();

        if (city.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Please enter a city name!");
            return;
        }

        searchButton.setEnabled(false);
        refreshButton.setEnabled(false);

        statusLabel.setText("Fetching weather information...");

        SwingWorker<WeatherData, Void> worker =
                new SwingWorker<WeatherData, Void>() {

            @Override
            protected WeatherData doInBackground()
                    throws Exception {

                return weatherService.getWeather(city);
            }

            @Override
            protected void done() {

                try {

                    WeatherData data = get();

                    lastWeather = data;

                    forecastButton.setEnabled(true);

                    cityLabel.setText(data.getCity());

                    temperatureLabel.setText(
                            String.format("%.1f °C",
                                    data.getTemperature()));

                    conditionLabel.setText(
                            data.getWeatherCondition());

                    weatherIconLabel.setText(
                            getWeatherIcon(data.getWeatherCondition()));

                    minLabel.setText(
                            String.format("%.1f °C",
                                    data.getMinTemperature()));

                    maxLabel.setText(
                            String.format("%.1f °C",
                                    data.getMaxTemperature()));

                    humidityLabel.setText(
                            data.getHumidity() + "%");

                    windLabel.setText(
                            String.format("%.1f km/h",
                                    data.getWindSpeed()));

                    statusLabel.setText(
                            "Weather updated successfully!");

                } catch (Exception ex) {

                    statusLabel.setText(
                            "Unable to fetch weather data.");

                    JOptionPane.showMessageDialog(
                            WeatherGUI.this,
                            "Error: " + ex.getMessage(),
                            "Weather Error",
                            JOptionPane.ERROR_MESSAGE);

                } finally {

                    searchButton.setEnabled(true);
                    refreshButton.setEnabled(true);
                }
            }
        };

        worker.execute();
    }

    // Displays the seven-day weather forecast
    private void showForecast() {

        if (lastWeather == null) {
            JOptionPane.showMessageDialog(
                    this, "Please search for a city first!");
            return;
        }

        JFrame forecastFrame = new JFrame("7-Day Weather Forecast");
        forecastFrame.setSize(450, 500);
        forecastFrame.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridLayout(7, 1, 8, 8));
        panel.setBackground(background);

        panel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        String[] dates = lastWeather.getForecastDates();
        double[] min = lastWeather.getForecastMin();
        double[] max = lastWeather.getForecastMax();
        int[] codes = lastWeather.getForecastCodes();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd MMM yyyy");

        for (int i = 0; i < 7; i++) {

            JPanel card = new JPanel(new GridLayout(2, 1));
            card.setBackground(cardColor);

            card.setBorder(BorderFactory.createLineBorder(
                    new Color(210, 232, 245)));

            LocalDate date = LocalDate.parse(dates[i]);

            JLabel dateLabel = new JLabel(
                    date.format(formatter), JLabel.CENTER);

            dateLabel.setForeground(darkBlue);
            dateLabel.setFont(
                    new Font("Arial", Font.BOLD, 15));

            String forecastCondition =
                    weatherService.getWeatherCondition(codes[i]);

            String icon = getWeatherIcon(forecastCondition);

            JLabel detailsLabel = new JLabel(
                    String.format("%s  %.1f °C - %.1f °C  |  %s",
                            icon, min[i], max[i], forecastCondition),
                    JLabel.CENTER);

            detailsLabel.setForeground(darkBlue);
            detailsLabel.setFont(
                    new Font("Segoe UI Emoji", Font.PLAIN, 15));

            card.add(dateLabel);
            card.add(detailsLabel);

            panel.add(card);
        }

        JScrollPane scrollPane = new JScrollPane(panel);
        scrollPane.getViewport().setBackground(background);

        forecastFrame.add(scrollPane);
        forecastFrame.setVisible(true);
    }

    // Returns an icon based on weather condition
    private String getWeatherIcon(String condition) {

        switch (condition) {

            case "Clear Sky":
                return "☀️";

            case "Partly Cloudy":
                return "⛅";

            case "Foggy":
                return "🌫️";

            case "Drizzle / Rain":
            case "Rain Showers":
                return "🌧️";

            case "Snow":
            case "Snow Showers":
                return "❄️";

            case "Thunderstorm":
                return "⛈️";

            default:
                return "🌤️";
        }
    }

    // Refreshes the previously searched city's weather
    private void refreshWeather() {

        if (cityField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Please search for a city first!");

            return;
        }

        searchWeather();
    }
}