
package NonUser;

import java.time.LocalDate;

public class WeatherInfo {

    private LocalDate date;
    private double temperature;
    private String windDirection;


    // Constructor
    public WeatherInfo(LocalDate date, double temperature,
                       String windDirection) {

        this.date = date;
        this.temperature = temperature;
        this.windDirection = windDirection;
    }


    // Date Getter and Setter
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }


    // Temperature Getter and Setter
    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }


    // Wind Direction Getter and Setter
    public String getWindDirection() {
        return windDirection;
    }

    public void setWindDirection(String windDirection) {
        this.windDirection = windDirection;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    @Override
    public String toString() {
        return "WeatherInfo{" +
                "date=" + date +
                ", temperature='" + temperature + '\'' +
                ", windDirection='" + windDirection + '\'' +
                ", condition='" + condition + '\'' +
                '}';
    }

}
