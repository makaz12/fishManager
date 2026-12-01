package org.example.fishmanager.MariaDB;

import org.example.fishmanager.DAO.FishDAO;
import org.example.fishmanager.Database.Database;
import org.example.fishmanager.pojo.Fish;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import static org.example.fishmanager.Database.DBConst.*;

public class FishTable implements FishDAO {
    private static FishTable instance;
    Database db = Database.getInstance();
    ArrayList<Fish> fish;

    private FishTable(){

    }

    @Override
    public ArrayList<Fish> getAllFish() {
        String query = "SELECT * FROM " + TABLE_FISH;
        fish = new ArrayList<>();
        try{
            Statement getCoins = db.getConnection().createStatement();
            ResultSet resultSet = getCoins.executeQuery(query);
            while(resultSet.next()){
                fish.add(new Fish(
                        resultSet.getInt(FISH_COLUMN_ID),
                        resultSet.getString(FISH_COLUMN_NAME),
                        resultSet.getString(FISH_COLUMN_SCI_NAME),
                        resultSet.getBoolean(FISH_COLUMN_NATIVE),
                        resultSet.getString(FISH_COLUMN_IMAGE)
                ));
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return fish;
    }

    @Override
    public Fish getFish(int id) {
        String query = "SELECT * FROM " + TABLE_FISH +
                " WHERE " + FISH_COLUMN_ID + " = " + id;
        try{
            Statement getCoins = db.getConnection().createStatement();
            ResultSet resultSet = getCoins.executeQuery(query);
            if(resultSet.next()){
                Fish fish = new Fish(
                        resultSet.getInt(FISH_COLUMN_ID),
                        resultSet.getString(FISH_COLUMN_NAME),
                        resultSet.getString(FISH_COLUMN_SCI_NAME),
                        resultSet.getBoolean(FISH_COLUMN_NATIVE),
                        resultSet.getString(FISH_COLUMN_IMAGE)
                );
                return fish;
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    public static FishTable getInstance() {
        if(instance == null){
            instance = new FishTable();
        }
        return instance;
    }
}
