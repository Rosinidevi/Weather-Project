package com.example.project.util;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.example.project.entity.WeatherEntity;
import com.opencsv.CSVReader;

@Component
public class CsvHelper {

    public List<WeatherEntity> parseCsv(InputStream inputStream) {

        List<WeatherEntity> list = new ArrayList<>();

        try (CSVReader reader = new CSVReader(new InputStreamReader(inputStream))) {

            String[] row;
            reader.readNext();

            while ((row = reader.readNext()) != null) {

                WeatherEntity weather = new WeatherEntity();
                weather.setCity(row[0]);
                weather.setDate(row[1]);
                weather.setTemperature(Double.parseDouble(row[2]));
                weather.setHumidity(Double.parseDouble(row[3]));
                weather.setWindSpeed(Double.parseDouble(row[4]));

                list.add(weather);
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to parse CSV file", e);
        }

        return list;
    }
}