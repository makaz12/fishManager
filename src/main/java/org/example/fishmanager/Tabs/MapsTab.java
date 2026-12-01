package org.example.fishmanager.Tabs;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.concurrent.Worker;
import javafx.scene.control.Tab;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import org.example.fishmanager.MariaDB.MapFishView;
import org.example.fishmanager.pojo.MapFish;
import java.util.List;

public class MapsTab extends Tab {
    private static  MapsTab instance;
    WebEngine engine;
    private MapsTab(){
        this.setText("Fish Map");
        List<MapFish> sightings = MapFishView.getInstance().getAllFishSightings();
        WebView webView= new WebView();
        engine = webView.getEngine();
        engine.load(getClass().getResource("/org/example/fishmanager/html/map.html").toExternalForm());
        engine.getLoadWorker().stateProperty().addListener(new ChangeListener<Worker.State>() {
            @Override
            public void changed(ObservableValue<? extends Worker.State> observable, Worker.State oldValue, Worker.State newValue) {
                if(newValue == Worker.State.SUCCEEDED){
                    for(MapFish sighting : sightings ) {
                        engine.executeScript(
                                "L.marker(["+sighting.getLat()+","+sighting.getLon() +
                                "]).addTo(fishLayer).bindPopup('"+sighting.getName() + " " +sighting.getTimestamp()+"');");
                    }
                }
            }
        });
        this.setContent(webView);
    }
    public void refresh(){
        List<MapFish> sightings = MapFishView.getInstance().getAllFishSightings();
        engine.executeScript("fishLayer.clearLayers();");
        for(MapFish sighting : sightings ) {
            engine.executeScript(
                    "L.marker(["+sighting.getLat()+","+sighting.getLon() +
                            "]).addTo(fishLayer).bindPopup('"+sighting.getName() + " " +sighting.getTimestamp()+"');");
        }
    }
    public  static  MapsTab getInstance() {
        if(instance == null){
            instance = new MapsTab();
        }
        return instance;
    }
}
