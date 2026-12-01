package org.example.fishmanager.Tabs;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;
import org.example.fishmanager.MariaDB.*;
import org.example.fishmanager.pojo.*;
import java.time.LocalDateTime;

public class UpdateItemPane extends GridPane {

    private static UpdateItemPane instance;
    private Button update = new Button("Update");
    private FishSighting sighting = new FishSighting();
    ComboBox<Fish> comboName = new ComboBox<>();
    TextField fishWeight = new TextField();
    TextField fishLength = new TextField();
    ComboBox<Sex> comboSex = new ComboBox<>();
    TextField tfLat = new TextField();
    TextField tfLon = new TextField();
    ComboBox<Zone> comboZone = new ComboBox<>();
    ComboBox<Weather> comboWeather = new ComboBox<>();


    private UpdateItemPane(){
        this.setPadding(new Insets(10,10,10,10));
        this.setVgap(10);
        this.setHgap(10);
        //Access the tables
        FishTable fishTable = FishTable.getInstance();
        SexTable sexTable = SexTable.getInstance();
        WeatherTable weatherTable = WeatherTable.getInstance();
        ZoneTable zoneTable = ZoneTable.getInstance();
        FishSightingTable sightingTable = FishSightingTable.getInstance();
        Text name = new Text("Fish Type:");
        comboName.setItems(FXCollections.observableList(fishTable.getAllFish()));
        comboName.getSelectionModel().select(0);
        this.add(name, 0,0);
        this.add(comboName, 1,0);
        Text weight = new Text("Weight (lbs)");
        this.add(weight, 0,1);
        this.add(fishWeight, 1,1);
        Text length = new Text("Length (Inches)");
        this.add(length, 0,2);
        this.add(fishLength, 1,2);
        Text sex = new Text("Sex");
        comboSex.setItems(FXCollections.observableList(sexTable.getAll()));
        comboSex.getSelectionModel().select(0);
        this.add(sex, 0,3);
        this.add(comboSex, 1,3);
        Text lat = new Text("Latitude: ");
        this.add(lat, 0,4);
        this.add(tfLat, 1,4);
        Text lon = new Text("Longitude: ");
        this.add(lon, 0,5);
        this.add(tfLon, 1,5);
        Text zone = new Text("Zone");
        comboZone.setItems(FXCollections.observableList(zoneTable.getAllZones()));
        comboZone.getSelectionModel().select(0);
        this.add(zone, 0,6);
        this.add(comboZone, 1,6);
        Text weather = new Text("Weather");
        comboWeather.setItems(FXCollections.observableList(weatherTable.getAllWeather()));
        comboWeather.getSelectionModel().select(0);
        this.add(weather, 0,7);
        this.add(comboWeather, 1,7);

        Button submit = new Button("Update");
        submit.setOnAction(e->{
            sighting.setFishId(comboName.getSelectionModel().getSelectedItem().getId());
            sighting.setWeight(Double.parseDouble(fishWeight.getText()));
            sighting.setLength(Double.parseDouble(fishLength.getText()));
            sighting.setSex(comboSex.getSelectionModel().getSelectedItem().getId());
            sighting.setLongitude(Double.parseDouble(tfLon.getText()));
            sighting.setLatitude(Double.parseDouble(tfLat.getText()));
            sighting.setZoneId(comboZone.getSelectionModel().getSelectedItem().getId());
            sighting.setWeatherId(comboWeather.getSelectionModel().getSelectedItem().getId());
            sightingTable.updateFishSighting(sighting);
            StatsTab.getInstance().generateChart();
            ManagementTab.getInstance().refreshTable();
            MapsTab.getInstance().refresh();
        });
        this.add(submit, 0, 8);
    }
    public void update(FishSighting sighting){
        this.sighting = sighting;
        comboName.getSelectionModel().select(sighting.getFishId()-1);
        fishWeight.setText(String.valueOf(sighting.getWeight()));
        fishLength.setText(String.valueOf(sighting.getLength()));
        comboSex.getSelectionModel().select(sighting.getSex()-1);
        tfLat.setText(String.valueOf(sighting.getLatitude()));
        tfLon.setText(String.valueOf(sighting.getLongitude()));
        comboZone.getSelectionModel().select(sighting.getZoneId()-1);
        comboWeather.getSelectionModel().select(sighting.getWeatherId()-1);
    }
    public static UpdateItemPane getInstance() {
        if(instance == null){
            instance = new UpdateItemPane();
        }
        return instance;
    }
}
