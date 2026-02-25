package com.example.project.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "weather")
public class WeatherEntity {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private Long  id;

    private String city;
    private String date;
    private double temperature;
    private double humidity;
    private double windSpeed;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) { this.temperature = temperature; }

    public double getHumidity() { return humidity; }
    public void setHumidity(double humidity) { this.humidity = humidity; }

    public double getWindSpeed() { return windSpeed; }
    public void setWindSpeed(double windSpeed) { this.windSpeed = windSpeed; }
}