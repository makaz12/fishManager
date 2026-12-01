import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {



        Fish[] fishList = {
                new Fish(13.2, 6.1, "F", "Swordfish"),
        new Fish(9.8, 5.8, "M", "Whale"),
        new Fish(11.2, 4.5, "F", "Tilapia"),
        new Fish(14.1, 6.7, "M", "Cod"),
        new Fish(8.7, 4.3, "F", "Salmon"),
        new Fish(10.9, 4.9, "M", "Mackerel"),
        new Fish(13.7, 8.0, "F", "Shark"),
        new Fish(7.8, 3.5, "F", "Carp"),
        new Fish(15.2, 7.1, "M", "Salmon"),

        new Fish(11.7, 5.3, "M", "Trout"),
        new Fish(16.3, 7.4, "F", "Tilapia"),
        new Fish(12.6, 6.4, "F", "Shark"),
        new Fish(10.2, 4.1, "M", "Tuna"),
        new Fish(15, 4.8, "M", "Salmon"),
        new Fish(8.4, 3.7, "M", "Sardine"),
        new Fish(18.1, 9.2, "M", "Shark"),
        new Fish(12.3, 5.6, "M", "Catfish"),
        new Fish(14.6, 6.2, "M", "Tilapia"),

        new Fish(9.6, 4.4, "F", "Bass"),
        new Fish(11.9, 5.5, "F", "Salmon"),
        new Fish(7.5, 3.2, "M", "Shark"),
        new Fish(13.5, 5.9, "F", "Tuna"),
        new Fish(15.7, 7.8, "M", "Piranha"),
        new Fish(10.5, 3.9, "F", "Tilapia"),
        new Fish(16.8, 8.5, "M", "Whale"),
        new Fish(11.5, 5.2, "F", "Herring"),
        new Fish(12.8, 5.1, "M", "Tilapia"),

        new Fish(8.9, 3.8, "F", "Trout"),
        new Fish(13.4, 6.8, "M", "Salmon"),
        new Fish(9.4, 4.7, "F", "Whale"),
        new Fish(15, 3.6, "M", "Tilapia"),
        };

        int count = 0;
        int num= 1;
        Arrays.sort(fishList);
        String currentSpecies = "";
//        ArrayList<Fish> ordered = new ArrayList<>();
//        Fish[] ordered;
//            int index = 0;
//            Fish orderedFish = new Fish();
//            for(Fish fish : fishList){
//                if(!ordered.contains(fish)) {
//                    for (int i = 0; i<fishList.length; i++) {
//                        if (fishList[i].getSpecies().equals(fish.getSpecies())) {
//                            System.out.println(fishList[i]);
//                            index = i;
//                        }
//
//                }
//                orderedFish = fishList[index];
//                ordered.add(orderedFish);
//            }
//
//        ordered.sort(orderedFish);

        for(Fish fish : fishList){
            if(!fish.getSpecies().equals(currentSpecies)){
                currentSpecies = fish.getSpecies();
                System.out.println("\t" +currentSpecies +"------");
            }
            System.out.println(fish);
        }

    }
}