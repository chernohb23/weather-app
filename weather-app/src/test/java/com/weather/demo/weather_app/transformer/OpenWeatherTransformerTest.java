package com.weather.demo.weather_app.transformer;

import com.weather.demo.weather_app.domain.CityWeather;
import com.weather.demo.weather_app.entity.OpenWeatherResponseEntity;
import com.weather.demo.weather_app.entity.WeatherEntity;
import com.weather.demo.weather_app.entity.WeatherResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OpenWeatherTransformerTest {
    private OpenWeatherTransformer transformer;

    @BeforeEach
    void setUp() {
        transformer = new OpenWeatherTransformer();
    }

    @Test
    public void shouldTransformToDomain(){
        final WeatherEntity weatherEntity = WeatherEntity.builder()
                .main("Rain")
                .desc("Lots of rain")
                .build();

        final WeatherEntity[] weatherEntities = {weatherEntity};

        final OpenWeatherResponseEntity entity = OpenWeatherResponseEntity.builder()
                .weather(weatherEntities)
                .build();

        final CityWeather cityWeather = transformer.transformToDomain(entity);

        assertAll("Should return domain city weather",
                () -> assertEquals(entity.getWeather()[0].getMain(), cityWeather.getWeather()),
                () -> assertEquals(entity.getWeather()[0].getDesc(), cityWeather.getDetails())
        );
    }

    @Test
    public void shouldTransformToEntity(){
        final CityWeather cityWeather = CityWeather.builder()
                .weather("Rain")
                .details("Lots of rain")
                .build();

        final WeatherResponse weatherResponse = transformer.transformToEntity(cityWeather);

        assertAll("Should return entity city weather",
                () -> assertEquals(cityWeather.getWeather(), weatherResponse.getWeather()),
                () -> assertEquals(cityWeather.getDetails(), weatherResponse.getDetails())
        );
    }

}