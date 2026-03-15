package com.weatherApi.Weather_Api.dto;

public class Root{
    public Location location;
    public Current current;
    public ForeCast forecast;

    public Root(Current current , Location location, ForeCast forecast) {
        this.current = current;
        this.location=location;
        this.forecast=forecast;
    }

    public Root() {
    }

    public Current getCurrent() {
        return current;
    }

    public void setCurrent(Current current) {
        this.current = current;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public ForeCast getForecast() {
        return forecast;
    }

    public void setForecast(ForeCast forecast) {
        this.forecast = forecast;
    }
}