package com.weatherapp.Weather.repository;

import com.weatherapp.Weather.model.WeatherSearch;
import com.weatherapp.Weather.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface WeatherSearchRepository extends JpaRepository<WeatherSearch, Long> {
    List<WeatherSearch> findByUser(User user);
}
