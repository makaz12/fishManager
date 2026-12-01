import java.util.ArrayList;
import java.util.Collection;

public class Fish implements Comparable<Fish>{
    private double weight;
    private double length;
    private String sex;
    private String species;

    //no args constructor
    public Fish(){}

    //constructor


    public Fish(double weight, double length, String sex, String species) {
        this.weight = weight;
        this.length = length;
        this.sex = sex;
        this.species = species;
    }

    //convert double to int
    public int convert( double number){
        return (int) Math.floor((number));
    }

    //compareTo method
    @Override
    public int compareTo(Fish next){
        int compareSpecies = this.species.compareTo(next.species);
        if(compareSpecies != 0){
            return compareSpecies;
        }
        return Double.compare(next.weight, this.weight);

    }
//    public Fish getHeavierFish(Fish fish1, Fish fish2) {
//        if (fish1.compareTo(fish2) > 0) {
//            return fish1;
//        } else {
//            return fish2;
//        }
//    }

    //getters

    public double getWeight() {
        return weight;
    }

    public double getLength() {
        return length;
    }

    public String getSex() {
        return sex;
    }

    public String getSpecies() {
        return species;
    }

    //setters

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    @Override
    public String toString() {
        return "This is a " + getSpecies() +" the following characteristics: \n" +
                "Weight: " + getWeight() + "oz\n" +
                "Length: " + getLength() + "inch(es)\n" +
                "Sex: " + getSex() ;
    }


}
