package com.weatherapp.Weather.controller;

import com.weatherapp.Weather.model.User;
import com.weatherapp.Weather.model.WeatherSearch;
import com.weatherapp.Weather.repository.WeatherSearchRepository;
import com.weatherapp.Weather.service.UserService;
import com.weatherapp.Weather.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {
    @Autowired private WeatherService weatherService;
    @Autowired private UserService userService;
    @Autowired private WeatherSearchRepository searchRepo;

    @GetMapping
    public ResponseEntity<?> getWeather(@RequestParam String city, Principal principal) {
        String weatherResult = weatherService.getWeather(city);

        if (principal != null) {
            User user = (User) userService.loadUserByUsername(principal.getName());
            WeatherSearch ws = new WeatherSearch();
            ws.setCity(city);
            ws.setWeatherResult(weatherResult);
            ws.setSearchedAt(LocalDateTime.now());
            ws.setUser(user);
            searchRepo.save(ws);
        }
        return ResponseEntity.ok(weatherResult);
    }
}