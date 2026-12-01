package org.example.fishmanager.Tabs;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Button;
import javafx.scene.control.Tab;
import javafx.scene.layout.BorderPane;
import org.example.fishmanager.Database.DBConst;
import org.example.fishmanager.Database.Database;
import org.example.fishmanager.MariaDB.FishSightingTable;
import org.example.fishmanager.MariaDB.FishTable;
import org.example.fishmanager.pojo.Fish;
import org.example.fishmanager.pojo.FishSighting;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class StatsTab extends Tab {
    private static  StatsTab instance;
    private PieChart chart;


    private StatsTab(){
        this.setText("Statistics");
        this.selectedProperty().addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
                if(newValue == true){
                    generateChart();
                }
            }
        });
        BorderPane root = new BorderPane();
        chart = new PieChart();
        chart.setTitle("All Fish Found");
        chart.setLabelsVisible(true);
        root.setCenter(chart);
        this.setContent(root);
    }

    public void generateChart() {
        FishSightingTable sightingTable = FishSightingTable.getInstance();
        FishTable fishTable = FishTable.getInstance();
        //Grab a list of all the coin types
        ArrayList<Fish> fishies = fishTable.getAllFish();
        ArrayList<PieChart.Data> data = new ArrayList<>();
        for(Fish fish : fishies){
            try {
                ResultSet resultSet = Database.getInstance().getConnection().prepareStatement("SELECT COUNT(*) as count FROM " + DBConst.TABLE_SIGHTING + " WHERE "
                        + DBConst.SIGHTING_COLUMN_FISH_ID + " = '" + fish.getId() + "'").executeQuery();
                resultSet.next();
                int count = resultSet.getInt("count");
                //"PENNY", 5
                if(count > 0) {
                    data.add(new PieChart.Data(fish.getName(), count));
                }
            } catch (Exception e){
                e.printStackTrace();
            }
        }
        ObservableList<PieChart.Data> chartData
                = FXCollections.observableArrayList(data);
        chart.setData(chartData);
    }

    public static StatsTab getInstance() {
        if(instance == null){
            instance = new StatsTab();
        }
        return instance;
    }
}
