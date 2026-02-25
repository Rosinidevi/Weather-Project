package com.example.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.project.entity.WeatherEntity;
import com.example.project.service.WeatherService;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    @Autowired
    private WeatherService service;

    @PostMapping("/upload")
    public String uploadCsv(@RequestParam("file") MultipartFile file) {
        service.uploadCsv(file);
        return "CSV uploaded successfully";
    }

    @GetMapping("/all")
    public List<WeatherEntity> getAll(
            @RequestParam(required = false) String sortBy) {
        return service.getAll(sortBy);
    }

    @GetMapping("/city/{city}")
    public List<WeatherEntity> getByCity(
            @PathVariable String city,
            @RequestParam(required = false) String sortBy) {
        return service.getByCity(city, sortBy);
    }

    @GetMapping("/date/{date}")
    public List<WeatherEntity> getByDate(
            @PathVariable String date,
            @RequestParam(required = false) String sortBy) {
        return service.getByDate(date, sortBy);
    }

    @GetMapping("/hot/{temp}")
    public List<WeatherEntity> hotDays(
            @PathVariable double temp,
            @RequestParam(required = false) String sortBy) {
        return service.getHotDays(temp, sortBy);
    }
}