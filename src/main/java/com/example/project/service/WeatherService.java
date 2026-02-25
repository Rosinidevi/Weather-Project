package com.example.project.service;

import java.util.List;
import org.springframework.web.multipart.MultipartFile;
import com.example.project.entity.WeatherEntity;

public interface WeatherService {

    void uploadCsv(MultipartFile file);

    List<WeatherEntity> getAllWeather();

    List<WeatherEntity> getByCity(String city);

    List<WeatherEntity> getByTemperature(double temp);

    List<WeatherEntity> sortByField(String field);
}