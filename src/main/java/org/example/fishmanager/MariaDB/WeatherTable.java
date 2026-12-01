package org.example.fishmanager.MariaDB;

import org.example.fishmanager.DAO.SexDAO;
import org.example.fishmanager.DAO.WeatherDAO;
import org.example.fishmanager.Database.Database;
import org.example.fishmanager.pojo.Sex;
import org.example.fishmanager.pojo.Weather;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import static org.example.fishmanager.Database.DBConst.*;

public class WeatherTable implements WeatherDAO {
    private static WeatherTable instance;
    Database db = Database.getInstance();
    ArrayList<Weather> weathers;

    private WeatherTable(){

    }

    @Override
    public ArrayList<Weather> getAllWeather() {
        String query = "SELECT * FROM " + TABLE_WEATHER;
        weathers = new ArrayList<>();
        try{
            Statement getCoins = db.getConnection().createStatement();
            ResultSet resultSet = getCoins.executeQuery(query);
            while(resultSet.next()){
                weathers.add(new Weather(
                        resultSet.getInt(WEATHER_COLUMN_ID),
                        resultSet.getString(WEATHER_COLUMN_NAME)
                ));
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return weathers;
    }

    @Override
    public Weather getWeather(int id) {
        String query = "SELECT * FROM " + TABLE_WEATHER +
                " WHERE " + WEATHER_COLUMN_ID + " = " + id;
        try{
            Statement getCoins = db.getConnection().createStatement();
            ResultSet resultSet = getCoins.executeQuery(query);
            if(resultSet.next()){
                Weather weather = new Weather(
                        resultSet.getInt(WEATHER_COLUMN_ID),
                        resultSet.getString(WEATHER_COLUMN_NAME));
                return weather;
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    public static WeatherTable getInstance() {
        if(instance == null){
            instance = new WeatherTable();
        }
        return instance;
    }
}
