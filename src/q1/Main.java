package q1;

import java.util.LinkedList;
import java.util.List;


public class Main {

    public static void main(String[] args) {
        List<String> cities = new LinkedList<>(); //String tipinde bir LinkedList oluşturur.

        cities.add("Ankara");
        cities.add("Istanbul");
        cities.add("Izmir");

        for (String city : cities) {
            System.out.println(city);
        }

    }

}
