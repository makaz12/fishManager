package main.java.org.example.fishmanager.Tabs;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Tab;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;
import org.example.fishmanager.MariaDB.*;
import org.example.fishmanager.pojo.*;

import java.time.LocalDateTime;

public class TrackTab extends Tab {
    private static TrackTab instance;

    private TrackTab(){
        this.setText("Track Fish");
        GridPane root = new GridPane();
        root.setPadding(new Insets(10));
        root.setHgap(10);
        root.setVgap(10);
        //Access the tables
        FishTable fishTable = FishTable.getInstance();
        SexTable sexTable = SexTable.getInstance();
        WeatherTable weatherTable = WeatherTable.getInstance();
        ZoneTable zoneTable = ZoneTable.getInstance();
        FishSightingTable sightingTable = FishSightingTable.getInstance();

        Text name = new Text("Fish Type:");
        ComboBox<Fish> comboName = new ComboBox<>();
        comboName.setItems(FXCollections.observableList(fishTable.getAllFish()));
        comboName.getSelectionModel().select(0);
        root.add(name, 0,0);
        root.add(comboName, 1,0);

        Text weight = new Text("Weight (lbs)");
        TextField fishWeight = new TextField();
        root.add(weight, 0,1);
        root.add(fishWeight, 1,1);

        Text length = new Text("Length (Inches)");
        TextField fishLength = new TextField();
        root.add(length, 0,2);
        root.add(fishLength, 1,2);


        Text sex = new Text("Sex");
        ComboBox<Sex> comboSex = new ComboBox<>();
        comboSex.setItems(FXCollections.observableList(sexTable.getAll()));
        comboSex.getSelectionModel().select(0);
        root.add(sex, 0,3);
        root.add(comboSex, 1,3);

        Text lat = new Text("Latitude: ");
        TextField tfLat = new TextField();
        root.add(lat, 0,4);
        root.add(tfLat, 1,4);

        Text lon = new Text("Longitude: ");
        TextField tfLon = new TextField();
        root.add(lon, 0,5);
        root.add(tfLon, 1,5);

        Text zone = new Text("Zone");
        ComboBox<Zone> comboZone = new ComboBox<>();
        comboZone.setItems(FXCollections.observableList(zoneTable.getAllZones()));
        comboZone.getSelectionModel().select(0);
        root.add(zone, 0,6);
        root.add(comboZone, 1,6);

        Text weather = new Text("Weather");
        ComboBox<Weather> comboWeather = new ComboBox<>();
        comboWeather.setItems(FXCollections.observableList(weatherTable.getAllWeather()));
        comboWeather.getSelectionModel().select(0);
        root.add(weather, 0,7);
        root.add(comboWeather, 1,7);

        Button submit = new Button("Submit");
        submit.setOnAction(e->{
            FishSighting sighting = new FishSighting(
                    comboName.getSelectionModel().getSelectedItem().getId(),
                    Double.parseDouble(fishWeight.getText()),
                    Double.parseDouble(fishLength.getText()),
                    comboSex.getSelectionModel().getSelectedItem().getId(),
                    Double.parseDouble(tfLon.getText()),
                    Double.parseDouble(tfLat.getText()),
                    comboZone.getSelectionModel().getSelectedItem().getId(),
                    comboWeather.getSelectionModel().getSelectedItem().getId(),
                    LocalDateTime.now()
            );
            sightingTable.addFishSighting(sighting);
                StatsTab.getInstance().generateChart();
                ManagementTab.getInstance().refreshTable();
                MapsTab.getInstance().refresh();
        });
        root.add(submit, 0, 8);

        this.setContent(root);
    }

    public static TrackTab getInstance() {
        if(instance == null){
            instance = new TrackTab();
        }
        return instance;
    }
}
