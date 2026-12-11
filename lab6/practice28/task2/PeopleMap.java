package practice28.task2;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class PeopleMap {
    public static HashMap<String, String> createMap() {
        HashMap<String, String> people = new HashMap<>();
        people.put("Иванов", "Иван");
        people.put("Петров", "Иван");
        people.put("Сидоров", "Иван");
        people.put("Волкова", "Анна");
        people.put("Козлова", "Анна");
        people.put("Смирнова", "Елена");
        people.put("Попов", "Павел");
        people.put("Григорьев", "Олег");
        people.put("Орлова", "Мария");
        people.put("Соколова", "Ирина");
        return people;
    }

    public static int getSameFirstNameCount(Map<String, String> people) {
        return countRepeated(people.values());
    }

    public static int getSameLastNameCount(Map<String, String> people) {
        return countRepeated(people.keySet());
    }

    private static int countRepeated(Collection<String> names) {
        Map<String, Integer> counts = new HashMap<>();
        for (String name : names) {
            Integer count = counts.get(name);
            if (count == null) {
                counts.put(name, 1);
            } else {
                counts.put(name, count + 1);
            }
        }

        int total = 0;
        for (int count : counts.values()) {
            if (count > 1) {
                total += count;
            }
        }
        return total;
    }

    public static void main(String[] args) {
        HashMap<String, String> people = createMap();
        if (people.size() != 10
                || getSameFirstNameCount(people) != 5
                || getSameLastNameCount(people) != 0) {
            throw new IllegalStateException("Проверка словаря не пройдена.");
        }
    }
}
