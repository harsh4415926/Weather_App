package com.weatherApi.Weather_Api.Controller;

import com.weatherApi.Weather_Api.Service.WeatherService;
import com.weatherApi.Weather_Api.dto.WeatherForeCast;
import com.weatherApi.Weather_Api.dto.WeatherResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/weather")
@CrossOrigin
public class Controller {
    @Autowired
 private WeatherService service;

    @GetMapping("/{city}")
    public String getWeatherData(@PathVariable String city) {
        return service.test();
    }

    @GetMapping("/my/{city}")
    public WeatherResponse getWeather(@PathVariable String city) {
            return service.getData(city);
    }
    @GetMapping("/forecast")
    public WeatherForeCast getForeCast(@RequestParam String city, @RequestParam int days) {
        return service.getForeCast(city,days);
    }
}
