package com.MyTutor2.weather.controller;

import com.MyTutor2.weather.application.WeatherQueryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    @Autowired
    private WeatherQueryService weatherQueryService;

    @GetMapping("/berlin")
    public Map<String,Object> getBerlinTemperature(){
        double temperature= weatherQueryService.getCurrentTemperatureInBerlin();
        return Map.of("city","Berlin","temperature",temperature,"units","°C");
    }

}
