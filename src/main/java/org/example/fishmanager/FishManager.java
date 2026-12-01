package org.example.fishmanager;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TabPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import org.example.fishmanager.Database.Database;
import org.example.fishmanager.Tabs.ManagementTab;
import org.example.fishmanager.Tabs.TrackTab;
import org.example.fishmanager.Tabs.MapsTab;
import org.example.fishmanager.Tabs.StatsTab;

import java.io.IOException;

public class FishManager extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        BorderPane root = new BorderPane();
        MenuBar menu =  new MenuBar();
        Menu file = new Menu("File");
        Menu credits = new Menu("Credits");
        MenuItem exit = new MenuItem("Exit");
        file.getItems().addAll(exit);
        menu.getMenus().addAll(file, credits);
        exit.setOnAction(e->{
            System.exit(0);
        });
        TabPane tabPane = new TabPane();
        tabPane.getTabs().addAll(TrackTab.getInstance(), MapsTab.getInstance(), ManagementTab.getInstance(), StatsTab.getInstance());
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        root.setTop(menu);
        root.setCenter(tabPane);
        Database.getInstance();
        Scene scene = new Scene(root, 1024, 768);
        stage.setTitle("Fish Management");
        stage.setScene(scene);
        stage.show();
    }
}
