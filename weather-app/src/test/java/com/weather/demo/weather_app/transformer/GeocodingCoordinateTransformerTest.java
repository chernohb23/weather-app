package com.weather.demo.weather_app.transformer;

import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class GeocodingCoordinateTransformerTest {
    private GeocodingCoordinateTransformer transformer;

    @BeforeEach
    void setUp() {
        transformer = new GeocodingCoordinateTransformer();
    }
}