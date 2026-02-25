package com.example.project.repository;

import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.project.entity.WeatherEntity;

public interface WeatherRepository extends JpaRepository<WeatherEntity, Long> {

    List<WeatherEntity> findByCity(String city, Sort sort);

    List<WeatherEntity> findByDate(String date, Sort sort);

    List<WeatherEntity> findByTemperatureGreaterThan(double temperature, Sort sort);
}