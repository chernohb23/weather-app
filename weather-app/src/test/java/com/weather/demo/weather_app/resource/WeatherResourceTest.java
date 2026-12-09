package com.weather.demo.weather_app.resource;

import com.weather.demo.weather_app.service.WeatherService;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
@WebMvcTest(WeatherResource.class)
class WeatherResourceTest {
    @MockitoBean
    private WeatherService weatherService;

    @Autowired
    private MockMvc mockMvc;

}