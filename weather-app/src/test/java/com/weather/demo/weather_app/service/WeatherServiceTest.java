package com.weather.demo.weather_app.service;

import com.weather.demo.weather_app.domain.CityCoordinates;
import com.weather.demo.weather_app.domain.CityWeather;
import com.weather.demo.weather_app.domain.WeatherRequestDetails;
import com.weather.demo.weather_app.entity.GeocodingCoordinatesEntity;
import com.weather.demo.weather_app.entity.OpenWeatherResponseEntity;
import com.weather.demo.weather_app.entity.WeatherEntity;
import com.weather.demo.weather_app.entity.WeatherResponse;
import com.weather.demo.weather_app.provider.GeocodingProvider;
import com.weather.demo.weather_app.provider.WeatherProvider;
import com.weather.demo.weather_app.transformer.GeocodingCoordinateTransformer;
import com.weather.demo.weather_app.transformer.OpenWeatherTransformer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@WebMvcTest(WeatherService.class)
class WeatherServiceTest {
    public static final String CITY = "Atlanta";
    public static final String LATITUDE = "50.85";
    public static final String LONGITUDE = "20.31";
    public static final String WEATHER = "Rain";
    public static final String DETAILS = "Lots of rain";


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

    @Test
    public void shouldReturnWeatherResponse() throws Exception {
        final WeatherRequestDetails requestDetails = WeatherRequestDetails.builder()
                .city(CITY)
                .build();

        mockGetCoordinates();
        mockCoordinatesTransformToDomain();
        mockGetWeather();
        mockWeatherTransformToEntity();

        final WeatherResponse weatherResponse = weatherService.getWeather(requestDetails);

        assertAll("Should return weather response",
                () -> assertEquals(WEATHER, weatherResponse.getWeather()),
                () -> assertEquals(DETAILS, weatherResponse.getDetails())
        );

    }

    // from GeocodingProvider
    private void mockGetCoordinates() throws Exception {
        final GeocodingCoordinatesEntity entity = GeocodingCoordinatesEntity.builder()
                .latitude(LATITUDE)
                .longitude(LONGITUDE)
                .build();

        when(geocodingProvider.getCoordinates(any())).thenReturn(entity);
    }

    // from GeocodingCoordinateTransformer
    private void mockCoordinatesTransformToDomain(){
        CityCoordinates cityCoordinates = CityCoordinates.builder()
                .latitude(LATITUDE)
                .longitude(LONGITUDE)
                .build();

        when(geocodingCoordinateTransformer.transformToDomain(any())).thenReturn(cityCoordinates);
    }

    // from WeatherProvider
    private void mockGetWeather() throws Exception {
        final WeatherEntity weatherEntity = WeatherEntity.builder()
                .main(WEATHER)
                .desc(DETAILS)
                .build();

        final WeatherEntity[] weatherEntities = {weatherEntity};

        final OpenWeatherResponseEntity entity = OpenWeatherResponseEntity.builder()
                .weather(weatherEntities)
                .build();

        when(weatherProvider.getWeather(any())).thenReturn(entity);
    }

    // OpenWeatherTransformer
    private void mockWeatherTransformToEntity(){
        WeatherResponse weatherResponse = WeatherResponse.builder()
                .weather(WEATHER)
                .details(DETAILS)
                .build();

        when(openWeatherTransformer.transformToEntity(any())).thenReturn(weatherResponse);
    }

}