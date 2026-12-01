package org.example.fishmanager.MariaDB;

import org.example.fishmanager.DAO.FishSightingDAO;
import org.example.fishmanager.Database.Database;
import org.example.fishmanager.pojo.FishSighting;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;

import static org.example.fishmanager.Database.DBConst.*;

public class FishSightingTable implements FishSightingDAO {
    private static FishSightingTable instance;
    Database db = Database.getInstance();
    ArrayList<FishSighting> sightings;

    private FishSightingTable(){

    }

    @Override
    public ArrayList<FishSighting> getAllFishSightings() {
        String query = "SELECT * FROM " + TABLE_SIGHTING;
        sightings = new ArrayList<>();
        try{
            Statement getCoins = db.getConnection().createStatement();
            ResultSet resultSet = getCoins.executeQuery(query);
            while(resultSet.next()){
                sightings.add(new FishSighting(
                        resultSet.getInt(SIGHTING_COLUMN_ID),
                        resultSet.getInt(SIGHTING_COLUMN_FISH_ID),
                        resultSet.getDouble(SIGHTING_COLUMN_WEIGHT),
                        resultSet.getDouble(SIGHTING_COLUMN_LENGTH),
                        resultSet.getInt(SIGHTING_COLUMN_SEX_ID),
                        resultSet.getDouble(SIGHTING_COLUMN_LONG),
                        resultSet.getDouble(SIGHTING_COLUMN_LAT),
                        resultSet.getInt(SIGHTING_COLUMN_ZONE_ID),
                        resultSet.getInt(SIGHTING_COLUMN_WEATHER_ID),
                        resultSet.getObject(SIGHTING_COLUMN_TIMESTAMP, LocalDateTime.class)
                ));
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return sightings;
    }

    @Override
    public FishSighting getFishSighting(int id) {
        String query = "SELECT * FROM " + TABLE_SIGHTING +
                " WHERE " + SIGHTING_COLUMN_ID + " = " + id;
        try{
            Statement getCoins = db.getConnection().createStatement();
            ResultSet resultSet = getCoins.executeQuery(query);
            if(resultSet.next()){
                FishSighting sighting = new FishSighting(
                        resultSet.getInt(SIGHTING_COLUMN_ID),
                        resultSet.getInt(SIGHTING_COLUMN_FISH_ID),
                        resultSet.getDouble(SIGHTING_COLUMN_WEIGHT),
                        resultSet.getDouble(SIGHTING_COLUMN_LENGTH),
                        resultSet.getInt(SIGHTING_COLUMN_SEX_ID),
                        resultSet.getDouble(SIGHTING_COLUMN_LONG),
                        resultSet.getDouble(SIGHTING_COLUMN_LAT),
                        resultSet.getInt(SIGHTING_COLUMN_ZONE_ID),
                        resultSet.getInt(SIGHTING_COLUMN_WEATHER_ID),
                        resultSet.getObject(SIGHTING_COLUMN_TIMESTAMP, LocalDateTime.class)
                );
                return sighting;
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void updateFishSighting(FishSighting sighting) {
        String query = "UPDATE " + TABLE_SIGHTING + " SET " +
                SIGHTING_COLUMN_WEIGHT + "= " + sighting.getWeight() + ", " +
                SIGHTING_COLUMN_LENGTH + "= " + sighting.getLength() + ", " +
                SIGHTING_COLUMN_SEX_ID + "= " + sighting.getSex() + ", " +
                SIGHTING_COLUMN_LONG + "= " + sighting.getLongitude() + ", " +
                SIGHTING_COLUMN_LAT + "= " + sighting.getLatitude() + ", " +
                SIGHTING_COLUMN_ZONE_ID + "= " + sighting.getZoneId() + ", " +
                SIGHTING_COLUMN_WEATHER_ID + "= " + sighting.getWeatherId()  +
                " WHERE " + SIGHTING_COLUMN_ID + " = " + sighting.getId()+";";
        try {
            db.getConnection().prepareStatement(query).executeUpdate();
            System.out.println("Record Updated");
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    @Override
    public void deleteFishSighting(int id) {
        String query  = "DELETE FROM " + TABLE_SIGHTING + " WHERE " +
                SIGHTING_COLUMN_ID + " = " + id;
        try {
            db.getConnection().prepareStatement(query).executeUpdate();
            System.out.println("Deleted record");
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    @Override
    public void addFishSighting(FishSighting sighting) {
        String query = "INSERT INTO " + TABLE_SIGHTING +
                "(" + SIGHTING_COLUMN_FISH_ID + ", " +
                SIGHTING_COLUMN_WEIGHT + ", " +
                SIGHTING_COLUMN_LENGTH+ ", " +
                SIGHTING_COLUMN_SEX_ID+ ", " +
                SIGHTING_COLUMN_LONG+ ", " +
                SIGHTING_COLUMN_LAT+ ", " +
                SIGHTING_COLUMN_ZONE_ID+ ", " +
                SIGHTING_COLUMN_WEATHER_ID+ ", " +
                SIGHTING_COLUMN_TIMESTAMP + ") VALUES ('" +
                sighting.getFishId() +"','" + sighting.getWeight() + "','" +
                sighting.getLength() +"','" + sighting.getSex() + "','" +
                sighting.getLongitude() +"','" + sighting.getLatitude() + "','" +
                sighting.getZoneId() +"','" + sighting.getWeatherId() + "','" +
                sighting.getTimeStamp() + "')";
        try{
            db.getConnection().prepareStatement(query).executeUpdate();
            System.out.println("Inserted Record");
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public static FishSightingTable getInstance() {
        if(instance == null){
            instance = new FishSightingTable();
        }
        return instance;
    }
}
