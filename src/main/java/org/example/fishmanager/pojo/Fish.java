package org.example.fishmanager.pojo;

public class Fish {
    private int id;
    private String name;
    private String sciName;
    private boolean nativeFish;
    private String imageURL;

    public Fish(int id, String name, String sciName, boolean nativeFish, String imageURL) {
        this.id = id;
        this.name = name;
        this.sciName = sciName;
        this.nativeFish = nativeFish;
        this.imageURL = imageURL;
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

    public String getSciName() {
        return sciName;
    }

    public void setSciName(String sciName) {
        this.sciName = sciName;
    }

    public boolean isNativeFish() {
        return nativeFish;
    }

    public void setNativeFish(boolean nativeFish) {
        this.nativeFish = nativeFish;
    }

    public String getImageURL() {
        return imageURL;
    }

    public void setImageURL(String imageURL) {
        this.imageURL = imageURL;
    }

    @Override
    public String toString() {
        return name;
    }
}
