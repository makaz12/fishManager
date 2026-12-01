package org.example.fishmanager.pojo;

import java.time.LocalDateTime;

public class MapFish {
    private int id;
    private String name;
    private double lon;
    private double lat;
    private LocalDateTime timestamp;

    public MapFish(int id, String name, double lon, double lat, LocalDateTime timestamp) {
        this.id = id;
        this.name = name;
        this.lon = lon;
        this.lat = lat;
        this.timestamp = timestamp;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getLon() {
        return lon;
    }

    public void setLon(double lon) {
        this.lon = lon;
    }

    public double getLat() {
        return lat;
    }

    public void setLat(double lat) {
        this.lat = lat;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
