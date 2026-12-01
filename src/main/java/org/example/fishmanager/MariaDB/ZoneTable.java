package org.example.fishmanager.MariaDB;
import org.example.fishmanager.DAO.ZoneDAO;
import org.example.fishmanager.Database.Database;
import org.example.fishmanager.pojo.Zone;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import static org.example.fishmanager.Database.DBConst.*;

public class ZoneTable implements ZoneDAO {
    private static ZoneTable instance;
    Database db = Database.getInstance();
    ArrayList<Zone> zones;

    private ZoneTable(){

    }

    @Override
    public ArrayList<Zone> getAllZones() {
        String query = "SELECT * FROM " + TABLE_ZONE;
        zones = new ArrayList<>();
        try{
            Statement getCoins = db.getConnection().createStatement();
            ResultSet resultSet = getCoins.executeQuery(query);
            while(resultSet.next()){
                zones.add(new Zone(
                        resultSet.getInt(ZONE_COLUMN_ID),
                        resultSet.getString(ZONE_COLUMN_NAME)
                ));
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return zones;
    }

    @Override
    public Zone getZone(int id) {
        String query = "SELECT * FROM " + TABLE_ZONE +
                " WHERE " + ZONE_COLUMN_ID + " = " + id;
        try{
            Statement getCoins = db.getConnection().createStatement();
            ResultSet resultSet = getCoins.executeQuery(query);
            if(resultSet.next()){
                Zone zone = new Zone(
                        resultSet.getInt(ZONE_COLUMN_ID),
                        resultSet.getString(ZONE_COLUMN_NAME));
                return zone;
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    public static ZoneTable getInstance() {
        if(instance == null){
            instance = new ZoneTable();
        }
        return instance;
    }
}
