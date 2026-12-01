package org.example.fishmanager.Tabs;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Button;
import javafx.scene.control.Tab;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import org.example.fishmanager.Database.DBConst;
import org.example.fishmanager.Database.Database;
import org.example.fishmanager.MariaDB.FishSightingTable;
import org.example.fishmanager.MariaDB.FishTable;
import org.example.fishmanager.pojo.Fish;
import org.example.fishmanager.pojo.FishSighting;

import java.sql.ResultSet;
import java.util.ArrayList;

public class ManagementTab extends Tab {
    private static ManagementTab instance;
    private PieChart chart;

    public TableView tableView;

    private ManagementTab(){
        this.setText("Fish Management");
        FishSightingTable sightingTable = FishSightingTable.getInstance();
        BorderPane root = new BorderPane();
        tableView = new TableView();
        //COIN NAME
        TableColumn<FishSighting, String> column =
                new TableColumn<>("Fish id");
        column.setCellValueFactory(
                e-> new SimpleStringProperty(String.valueOf(e.getValue().getId())));
        TableColumn<FishSighting, String> column1 =
                new TableColumn<>("Fish Type");
        column1.setCellValueFactory(
                e-> new SimpleStringProperty(String.valueOf(e.getValue().getFishId())));
        TableColumn<FishSighting, String> column2 =
                new TableColumn<>("Fish Length");
        column2.setCellValueFactory(
                e-> new SimpleStringProperty(String.valueOf(e.getValue().getLength())));
        TableColumn<FishSighting, String> column3 =
                new TableColumn<>("Fish Weight");
        column3.setCellValueFactory(
                e-> new SimpleStringProperty(String.valueOf(e.getValue().getWeight())));
        TableColumn<FishSighting, String> column4 =
                new TableColumn<>("Fish Latitude");
        column4.setCellValueFactory(
                e-> new SimpleStringProperty(String.valueOf(e.getValue().getLatitude())));
        TableColumn<FishSighting, String> column5 =
                new TableColumn<>("Fish Longitude");
        column5.setCellValueFactory(
                e-> new SimpleStringProperty(String.valueOf(e.getValue().getLongitude())));
        TableColumn<FishSighting, String> column6 =
                new TableColumn<>("Caught");

        column6.setCellValueFactory(
                e-> new SimpleStringProperty(String.valueOf(e.getValue().getTimeStamp())));

        tableView.getColumns().addAll(column,column1, column2, column3, column4, column5, column6);
        tableView.getItems().addAll(sightingTable.getAllFishSightings());// SELECT * FROM pretty_items;
        root.setCenter(tableView);
        Button removeItem = new Button("Remove Item");
        removeItem.setOnAction(e->{
            FishSighting remove = (FishSighting) tableView.getSelectionModel().getSelectedItem();
            sightingTable.deleteFishSighting(remove.getId());
            refreshTable();
            StatsTab.getInstance().generateChart();
        });

        tableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener() {
            @Override
            public void changed(ObservableValue observable, Object oldValue, Object newValue) {
                System.out.println("Changed");
                if(newValue != null){
                    UpdateItemPane.getInstance().update((FishSighting) newValue);
                }
            }
        });
        root.setBottom(removeItem);
        root.setRight(UpdateItemPane.getInstance());
        this.setContent(root);
    }
    public void refreshTable(){
        FishSightingTable table = FishSightingTable.getInstance();
        tableView.getItems().clear();
        tableView.getItems().addAll(table.getAllFishSightings());
    }
    public static ManagementTab getInstance() {
        if(instance == null){
            instance = new ManagementTab();
        }
        return instance;
    }
}
