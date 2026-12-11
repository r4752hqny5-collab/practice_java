package practice27.task3;

import practice27.task1.hashtab;

public class LookupDeleteDemo {
    public static void main(String[] args) {
        hashtab<String> dictionary = new hashtab<>();
        dictionary.hashtabAdd("Aa", "Первая запись");
        dictionary.hashtabAdd("BB", "Вторая запись");

        System.out.println("Поиск Aa: " + dictionary.hashtabLookup("Aa"));
        System.out.println("Удалено по ключу Aa: " + dictionary.hashtabDelete("Aa"));
        System.out.println("Поиск Aa после удаления: " + dictionary.hashtabLookup("Aa"));
        System.out.println("Поиск BB в той же цепочке: " + dictionary.hashtabLookup("BB"));
    }
}
