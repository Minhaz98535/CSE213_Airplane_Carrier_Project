package NonUser;

import java.io.Serializable;
import java.time.LocalDate;

public class WeatherReport implements Serializable {
    private LocalDate reportDate;
    private String time;
    private String waveHeight;
    private String windSpeed;
    private String windDirection;
    private String weatherCondition;
    private String airTemperature;
    private String seaTemperature;
    private String description;

    public WeatherReport(LocalDate reportDate, String time, String waveHeight, String windSpeed, String windDirection, String weatherCondition, String airTemperature, String seaTemperature, String description) {
        this.reportDate = reportDate;
        this.time = time;
        this.waveHeight = waveHeight;
        this.windSpeed = windSpeed;
        this.windDirection = windDirection;
        this.weatherCondition = weatherCondition;
        this.airTemperature = airTemperature;
        this.seaTemperature = seaTemperature;
        this.description = description;
    }

    public LocalDate getReportDate() { return reportDate; }
    public String getTime() { return time; }
    public String getWaveHeight() { return waveHeight; }
    public String getWindSpeed() { return windSpeed; }
    public String getWindDirection() { return windDirection; }
    public String getWeatherCondition() { return weatherCondition; }
    public String getAirTemperature() { return airTemperature; }
    public String getSeaTemperature() { return seaTemperature; }
    public String getDescription() { return description; }
}