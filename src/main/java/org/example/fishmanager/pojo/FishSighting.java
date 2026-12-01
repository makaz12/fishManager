package org.example.fishmanager.pojo;

import java.time.LocalDateTime;

public class FishSighting {
    private int id;
    private int fishId;
    private double weight;
    private double length;
    private int sex;
    private double longitude;
    private double latitude;
    private int zoneId;
    private int weatherId;
    private LocalDateTime timeStamp;

    public FishSighting() {
    }

    public FishSighting(int id, int fishId, double weight, double length, int sex, double longitude, double latitude, int zoneId, int weatherId, LocalDateTime timeStamp) {
        this.id = id;
        this.fishId = fishId;
        this.weight = weight;
        this.length = length;
        this.sex = sex;
        this.longitude = longitude;
        this.latitude = latitude;
        this.zoneId = zoneId;
        this.weatherId = weatherId;
        this.timeStamp = timeStamp;
    }

    public FishSighting(int fishId, double weight, double length, int sex, double longitude, double latitude, int zoneId, int weatherId, LocalDateTime timeStamp) {
        this.fishId = fishId;
        this.weight = weight;
        this.length = length;
        this.sex = sex;
        this.longitude = longitude;
        this.latitude = latitude;
        this.zoneId = zoneId;
        this.weatherId = weatherId;
        this.timeStamp = timeStamp;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getFishId() {
        return fishId;
    }

    public void setFishId(int fishId) {
        this.fishId = fishId;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public int getSex() {
        return sex;
    }

    public void setSex(int sex) {
        this.sex = sex;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public int getZoneId() {
        return zoneId;
    }

    public void setZoneId(int zoneId) {
        this.zoneId = zoneId;
    }

    public int getWeatherId() {
        return weatherId;
    }

    public void setWeatherId(int weatherId) {
        this.weatherId = weatherId;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }
}
