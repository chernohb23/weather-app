package com.weather.demo.weather_app.service;

import com.weather.demo.weather_app.provider.GeocodingProvider;
import com.weather.demo.weather_app.provider.WeatherProvider;
import com.weather.demo.weather_app.transformer.GeocodingCoordinateTransformer;
import com.weather.demo.weather_app.transformer.OpenWeatherTransformer;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
@WebMvcTest(WeatherService.class)
class WeatherServiceTest {
    @MockitoBean
    private GeocodingProvider geocodingProvider;
    @MockitoBean
    private WeatherProvider weatherProvider;
    @MockitoBean
    private GeocodingCoordinateTransformer geocodingCoordinateTransformer;
    @MockitoBean
    private OpenWeatherTransformer openWeatherTransformer;

    @InjectMocks
    private WeatherService weatherService;
}