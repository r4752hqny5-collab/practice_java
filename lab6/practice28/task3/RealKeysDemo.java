package practice28.task3;

import practice27.task1.hashtab;

public class RealKeysDemo {
    public static void main(String[] args) {
        hashtab<Double> table = new hashtab<>();
        table.hashtabAdd(1.25, "Первая запись");
        table.hashtabAdd(-3.5, "Вторая запись");
        table.hashtabAdd(2.75, "Третья запись");

        System.out.println("Хеш-индекс 1.25: " + table.hashtabHash(1.25));
        System.out.println("Поиск 1.25: " + table.hashtabLookup(1.25));
        System.out.println("Поиск -3.5: " + table.hashtabLookup(-3.5));
        System.out.println("Удалено по ключу 2.75: " + table.hashtabDelete(2.75));
        System.out.println("Поиск 2.75 после удаления: " + table.hashtabLookup(2.75));
    }
}
