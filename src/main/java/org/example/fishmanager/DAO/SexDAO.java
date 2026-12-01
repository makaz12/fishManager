package org.example.fishmanager.DAO;

import org.example.fishmanager.pojo.Sex;

import java.util.ArrayList;

public interface SexDAO {
    public Sex getSex(int id);
    public ArrayList<Sex> getAll();
}
