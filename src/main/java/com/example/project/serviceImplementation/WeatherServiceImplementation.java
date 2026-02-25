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
            repository.saveAll(csvHelper.parseCsv(file.getInputStream()));
        } catch (IOException e) {
            throw new RuntimeException("Failed to read CSV file", e);
        }
    }

    private Sort getSort(String sortBy) {
        return Sort.by(
                sortBy == null ? "id" : sortBy
        ).ascending();
    }

    @Override
    public List<WeatherEntity> getAll(String sortBy) {
        return repository.findAll(getSort(sortBy));
    }

    @Override
    public List<WeatherEntity> getByCity(String city, String sortBy) {
        return repository.findByCity(city, getSort(sortBy));
    }

    @Override
    public List<WeatherEntity> getByDate(String date, String sortBy) {
        return repository.findByDate(date, getSort(sortBy));
    }

    @Override
    public List<WeatherEntity> getHotDays(double temperature, String sortBy) {
        return repository.findByTemperatureGreaterThan(temperature, getSort(sortBy));
    }
}