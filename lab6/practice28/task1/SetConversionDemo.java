package practice28.task1;

import java.util.HashSet;
import java.util.TreeSet;

public class SetConversionDemo {
    public static TreeSet<String> toTreeSet(HashSet<String> source) {
        TreeSet<String> sorted = new TreeSet<>();
        for (String element : source) {
            sorted.add(element);
        }
        return sorted;
    }

    public static void main(String[] args) {
        HashSet<String> cities = new HashSet<>();
        cities.add("Москва");
        cities.add("Самара");
        cities.add("Казань");
        cities.add("Минск");
        cities.add("Москва");

        System.out.println("HashSet: " + cities);
        System.out.println("TreeSet: " + toTreeSet(cities));
    }
}
