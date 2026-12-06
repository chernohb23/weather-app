package com.weather.demo.weather_app.transformer;

import com.weather.demo.weather_app.domain.CityCoordinates;
import com.weather.demo.weather_app.entity.GeocodingCoordinatesEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GeocodingCoordinateTransformerTest {
    private GeocodingCoordinateTransformer transformer;

    @BeforeEach
    void setUp() {
        transformer = new GeocodingCoordinateTransformer();
    }

    @Test
    public void shouldTransformToDomain(){
        final GeocodingCoordinatesEntity entity = GeocodingCoordinatesEntity.builder()
                .latitude("13.0")
                .longitude("-50.5")
                .build();

        final CityCoordinates cityCoordinates = transformer.transformToDomain(entity);

        assertAll("Should return domain city coordinates",
                () -> assertEquals(entity.getLatitude(), cityCoordinates.getLatitude()),
                () -> assertEquals(entity.getLongitude(), cityCoordinates.getLongitude())
        );
    }
}