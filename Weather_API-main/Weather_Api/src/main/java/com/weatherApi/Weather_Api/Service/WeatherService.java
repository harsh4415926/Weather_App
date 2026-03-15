package com.weatherApi.Weather_Api.Service;

import com.weatherApi.Weather_Api.dto.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class WeatherService {
    @Value("${weather.api.key}")
    private String apikey;
    @Value("${weather.api.url}")
    private String apiurl;
    @Value("${weather.api.forecast.url}")
    private String apiweatherurl;
    public String test(){
        return "Good";
    }
    RestTemplate template=new RestTemplate();
    public WeatherResponse getData(String city){
        String url=apiurl+"?key="+apikey+"&q="+city;
        Root response=template.getForObject(url, Root.class);
        WeatherResponse weatherResponse=new WeatherResponse();
        weatherResponse.setCity(response.getLocation().name);
        weatherResponse.setRegion(response.getLocation().region);
        weatherResponse.setCountry(response.getLocation().country);
        weatherResponse.setCondition(response.getCurrent().getCondition().getText());
        weatherResponse.setTemprature(response.getCurrent().getTemp_c());
        return weatherResponse;
    }
    public WeatherForeCast getForeCast(String city, int days){
        WeatherForeCast weatherForeCast=new WeatherForeCast();
        WeatherResponse weatherResponse=getData(city);
        WeatherForeCast response=new WeatherForeCast();
        response.setWeatherResponse(weatherResponse);
        List<DayTemp> daylist=new ArrayList<>();
        String url=apiweatherurl+"?key="+apikey+"&q="+city+"&days="+days;
        Root apiresponse=template.getForObject(url, Root.class);
        ForeCast foreCast=apiresponse.getForecast();
        ArrayList<Forecastday> forecastdays=foreCast.getForecastday();
        for(Forecastday rs:forecastdays) {
            DayTemp d=new DayTemp();
            d.setDate(rs.getDate());
            d.setMinTemp(rs.getDay().mintemp_c);
            d.setAvgTemp(rs.getDay().avgtemp_c);
            d.setMaxTemp(rs.getDay().maxtemp_c);
            daylist.add(d);
        }
      response.setDayTemp(daylist);
      return response;
    }
}
