package org.example.fishmanager.DAO;

import org.example.fishmanager.pojo.Weather;

import java.util.ArrayList;

public interface WeatherDAO {
    public Weather getWeather(int id);
    public ArrayList<Weather> getAllWeather();
}
