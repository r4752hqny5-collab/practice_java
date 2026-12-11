package practice27.task2;

import practice27.task1.hashtab;

public class DictionaryTest {
    public static void main(String[] args) {
        String[] keys = {
                "Aa", "BB", "Москва", "Минск", "Казань",
                "Тула", "Самара", "Омск", "Пермь", "Томск"
        };
        hashtab<String> dictionary = new hashtab<>();
        for (int i = 0; i < keys.length; i++) {
            dictionary.hashtabAdd(keys[i], "Запись " + (i + 1));
        }

        if (dictionary.hashtabHash("Aa") != dictionary.hashtabHash("BB")) {
            throw new IllegalStateException("Ожидалась коллизия двух ключей.");
        }

        for (int i = 0; i < keys.length; i++) {
            String expected = "Запись " + (i + 1);
            String actual = dictionary.hashtabLookup(keys[i]);
            if (!expected.equals(actual)) {
                throw new IllegalStateException("Неверное значение по ключу " + keys[i]);
            }
            System.out.println(keys[i] + " [ " + actual + " ] ");
        }

        dictionary.hashtabAdd("Москва", "Обновлённая запись");
        if (!"Обновлённая запись".equals(dictionary.hashtabLookup("Москва"))) {
            throw new IllegalStateException("Значение не обновилось.");
        }
        dictionary.hashtabInit();
        if (dictionary.hashtabLookup("Москва") != null) {
            throw new IllegalStateException("Словарь должен быть пуст после инициализации.");
        }
        System.out.println("Проверены 10 ключей, коллизия, обновление и очистка.");
    }
}
