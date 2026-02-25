package com.example.project.serviceImplementation;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.project.entity.WeatherEntity;
import com.example.project.repository.WeatherRepository;
import com.example.project.service.WeatherService;
import com.example.project.util.CsvHelper;

@Service
public class WeatherServiceImplementation implements WeatherService {

    @Autowired
    private WeatherRepository repository;

    @Autowired
    private CsvHelper csvHelper;

    @Override
    public void uploadCsv(MultipartFile file) {
        try {
            List<WeatherEntity> data =
                    csvHelper.parseCsv(file.getInputStream());
            repository.saveAll(data);
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload and parse CSV file", e);
        }
    }

    @Override
    public List<WeatherEntity> getAllWeather() {
        return repository.findAll();
    }

    @Override
    public List<WeatherEntity> getByCity(String city) {
        return repository.findByCity(city);
    }

    @Override
    public List<WeatherEntity> getByTemperature(double temp) {
        return repository.findByTemperatureGreaterThan(temp);
    }

    @Override
    public List<WeatherEntity> sortByField(String field) {
        return repository.findAll(Sort.by(Sort.Direction.ASC, field));
    }
}