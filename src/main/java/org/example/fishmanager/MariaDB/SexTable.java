package org.example.fishmanager.MariaDB;

import org.example.fishmanager.DAO.FishDAO;
import org.example.fishmanager.DAO.SexDAO;
import org.example.fishmanager.Database.Database;
import org.example.fishmanager.pojo.Fish;
import org.example.fishmanager.pojo.Sex;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import static org.example.fishmanager.Database.DBConst.*;

public class SexTable implements SexDAO {
    private static SexTable instance;
    Database db = Database.getInstance();
    ArrayList<Sex> sex;

    private SexTable(){

    }

    @Override
    public ArrayList<Sex> getAll() {
        String query = "SELECT * FROM " + TABLE_SEX;
        sex = new ArrayList<>();
        try{
            Statement getCoins = db.getConnection().createStatement();
            ResultSet resultSet = getCoins.executeQuery(query);
            while(resultSet.next()){
                sex.add(new Sex(
                        resultSet.getInt(SEX_COLUMN_ID),
                        resultSet.getString(SEX_COLUMN_NAME)
                ));
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return sex;
    }

    @Override
    public Sex getSex(int id) {
        String query = "SELECT * FROM " + TABLE_SEX +
                " WHERE " + SEX_COLUMN_ID + " = " + id;
        try{
            Statement getCoins = db.getConnection().createStatement();
            ResultSet resultSet = getCoins.executeQuery(query);
            if(resultSet.next()){
                Sex sex = new Sex(
                        resultSet.getInt(SEX_COLUMN_ID),
                        resultSet.getString(SEX_COLUMN_NAME));
                return sex;
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    public static SexTable getInstance() {
        if(instance == null){
            instance = new SexTable();
        }
        return instance;
    }
}
