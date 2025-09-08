package org.example;

/**
 * This class represents the weather data structure from OpenWeatherMap API.
 * It maps JSON responses to Java objects using simple field mapping.
 */
public class WeatherData {
    private Main main;
    private Wind wind;
    private String name;
    private Sys sys;
    private Weather[] weather;

    // Getters and setters
    public Main getMain() { return main; }
    public void setMain(Main main) { this.main = main; }

    public Wind getWind() { return wind; }
    public void setWind(Wind wind) { this.wind = wind; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Sys getSys() { return sys; }
    public void setSys(Sys sys) { this.sys = sys; }

    public Weather[] getWeather() { return weather; }
    public void setWeather(Weather[] weather) { this.weather = weather; }

    /**
     * Inner class representing main weather data
     */
    public static class Main {
        private double temp;
        private double feels_like;
        private double temp_min;
        private double temp_max;
        private int pressure;
        private int humidity;

        // Getters and setters
        public double getTemp() { return temp; }
        public void setTemp(double temp) { this.temp = temp; }

        public double getFeelsLike() { return feels_like; }
        public void setFeelsLike(double feelsLike) { this.feels_like = feelsLike; }

        public double getTempMin() { return temp_min; }
        public void setTempMin(double tempMin) { this.temp_min = tempMin; }

        public double getTempMax() { return temp_max; }
        public void setTempMax(double tempMax) { this.temp_max = tempMax; }

        public int getPressure() { return pressure; }
        public void setPressure(int pressure) { this.pressure = pressure; }

        public int getHumidity() { return humidity; }
        public void setHumidity(int humidity) { this.humidity = humidity; }
    }

    /**
     * Inner class representing wind data
     */
    public static class Wind {
        private double speed;
        private int deg;

        // Getters and setters
        public double getSpeed() { return speed; }
        public void setSpeed(double speed) { this.speed = speed; }

        public int getDeg() { return deg; }
        public void setDeg(int deg) { this.deg = deg; }
    }

    /**
     * Inner class representing system data (country, sunrise, sunset)
     */
    public static class Sys {
        private String country;
        private long sunrise;
        private long sunset;

        // Getters and setters
        public String getCountry() { return country; }
        public void setCountry(String country) { this.country = country; }

        public long getSunrise() { return sunrise; }
        public void setSunrise(long sunrise) { this.sunrise = sunrise; }

        public long getSunset() { return sunset; }
        public void setSunset(long sunset) { this.sunset = sunset; }
    }

    /**
     * Inner class representing weather condition data
     */
    public static class Weather {
        private String main;
        private String description;
        private String icon;

        // Getters and setters
        public String getMain() { return main; }
        public void setMain(String main) { this.main = main; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }

        public String getIcon() { return icon; }
        public void setIcon(String icon) { this.icon = icon; }
    }
}