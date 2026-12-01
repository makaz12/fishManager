package org.example.fishmanager.DAO;
import org.example.fishmanager.pojo.Zone;

import java.util.ArrayList;

public interface ZoneDAO {
    public Zone getZone(int id);
    public ArrayList<Zone> getAllZones();
}
