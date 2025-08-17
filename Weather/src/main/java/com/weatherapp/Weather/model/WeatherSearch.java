package com.weatherapp.Weather.model;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class WeatherSearch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private String city;
    @Lob private String weatherResult;
    private LocalDateTime searchedAt;

    @ManyToOne private User user;

    public Long getId() { return id; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getWeatherResult() { return weatherResult; }
    public void setWeatherResult(String result) { this.weatherResult = result; }
    public LocalDateTime getSearchedAt() { return searchedAt; }
    public void setSearchedAt(LocalDateTime searchedAt) { this.searchedAt = searchedAt; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}
