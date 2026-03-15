package com.weatherApi.Weather_Api.dto;

public class Condition {
    public String text;
    public String icon;
    public int code;

    public Condition(int code ,String text,String icon) {
        this.code = code;
        this.text=text;
        this.icon=icon;
    }

    public Condition() {
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
