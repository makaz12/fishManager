package org.example.fishmanager.MariaDB;

import org.example.fishmanager.DAO.FishSightingDAO;
import org.example.fishmanager.Database.Database;
import org.example.fishmanager.pojo.FishSighting;
import org.example.fishmanager.pojo.MapFish;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;

import static org.example.fishmanager.Database.DBConst.*;

public class MapFishView {
        private static MapFishView instance;
    Database db = Database.getInstance();
    ArrayList<MapFish> sightings;

    private MapFishView(){

    }

    public ArrayList<MapFish> getAllFishSightings() {
        String query = "SELECT * FROM " + TABLE_FISH_MAP;
        sightings = new ArrayList<>();
        try{
            Statement getFish = db.getConnection().createStatement();
            ResultSet resultSet = getFish.executeQuery(query);
            while(resultSet.next()){
                sightings.add(new MapFish(
                        resultSet.getInt(SIGHTING_COLUMN_ID),
                        resultSet.getString(FISH_COLUMN_NAME),
                        resultSet.getDouble(SIGHTING_COLUMN_LONG),
                        resultSet.getDouble(SIGHTING_COLUMN_LAT),
                        resultSet.getObject(SIGHTING_COLUMN_TIMESTAMP, LocalDateTime.class)
                ));
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return sightings;
    }

    public static MapFishView getInstance() {
        if(instance == null){
            instance = new MapFishView();
        }
        return instance;
    }
}
