package com.example.project.util;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.example.project.entity.WeatherEntity;

@Component
public class CsvHelper {

    public List<WeatherEntity> parseCsv(InputStream inputStream) {

        List<WeatherEntity> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new InputStreamReader(inputStream))) {

            String line;
            boolean isHeader = true;

            while ((line = br.readLine()) != null) {

                // Skip header row
                if (isHeader) {
                    isHeader = false;
                    continue;
                }

                // Split CSV row
                String[] d = line.split(",");

                // Basic validation (avoid ArrayIndexOutOfBounds)
                if (d.length < 12) {
                    continue;
                }

                WeatherEntity weather = new WeatherEntity();

                /*
                 * Column mapping based on common weather datasets:
                 * d[0]  -> datetime_utc
                 * d[1]  -> city
                 * d[6]  -> humidity
                 * d[8]  -> pressure
                 * d[11] -> temperature
                 */

                weather.setDate(d[0].trim());
                weather.setCity(d[1].trim());

                weather.setHumidity(parseDoubleSafe(d[6]));
                weather.setPressure(parseDoubleSafe(d[8]));
                weather.setTemperature(parseDoubleSafe(d[11]));

                list.add(weather);
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to parse CSV file", e);
        }

        return list;
    }

    // Prevent NumberFormatException crashes
    private double parseDoubleSafe(String value) {
        try {
            return Double.parseDouble(value.trim());
        } catch (Exception e) {
            return 0.0;
        }
    }
}