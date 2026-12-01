package org.example.fishmanager.DAO;

import org.example.fishmanager.pojo.FishSighting;

import java.util.ArrayList;

public interface FishSightingDAO {
    public ArrayList<FishSighting> getAllFishSightings();
    public FishSighting getFishSighting(int id);
    public void updateFishSighting(FishSighting sighting);
    public void deleteFishSighting(int id);
    public void addFishSighting(FishSighting item);
}
