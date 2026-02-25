package com.example.project.service;

import java.util.List;
import org.springframework.web.multipart.MultipartFile;
import com.example.project.entity.WeatherEntity;

public interface WeatherService {

    void uploadCsv(MultipartFile file);

    List<WeatherEntity> getAll(String sortBy);

    List<WeatherEntity> getByCity(String city, String sortBy);

    List<WeatherEntity> getByDate(String date, String sortBy);

    List<WeatherEntity> getHotDays(double temperature, String sortBy);
}