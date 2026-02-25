package com.example.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.project.entity.WeatherEntity;
import com.example.project.service.WeatherService;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    @Autowired
    private WeatherService service;

    @PostMapping("/upload")
    public String upload(@RequestParam("file") MultipartFile file) {
        service.uploadCsv(file);
        return "CSV uploaded successfully";
    }
    // Get all data
    @GetMapping("/all")
    public List<WeatherEntity> getAll() {
        return service.getAllWeather();
    }
    // Filter by city
    @GetMapping("/city/{city}")
    public List<WeatherEntity> byCity(@PathVariable String city) {
        return service.getByCity(city);
    }
    // Filter by temperature
    @GetMapping("/temperature")
    public List<WeatherEntity> byTemp(@RequestParam double minTemp) {
        return service.getByTemperature(minTemp);
    }
    // Sorting
    @GetMapping("/sort")
    public List<WeatherEntity> sort(@RequestParam String field) {
        return service.sortByField(field);
    }
}