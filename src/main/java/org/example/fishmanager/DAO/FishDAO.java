package org.example.fishmanager.DAO;

import org.example.fishmanager.pojo.Fish;

import java.util.ArrayList;

public interface FishDAO {
    public Fish getFish(int id);
    public ArrayList<Fish> getAllFish();
}
