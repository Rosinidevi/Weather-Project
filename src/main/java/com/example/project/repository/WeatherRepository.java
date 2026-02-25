package com.example.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.project.entity.WeatherEntity;

public interface WeatherRepository  extends JpaRepository<WeatherEntity, Long> {
 
	List<WeatherEntity> findByCity(String city);
	List<WeatherEntity> findByTemperatureGreaterThan(double temperature);
}



