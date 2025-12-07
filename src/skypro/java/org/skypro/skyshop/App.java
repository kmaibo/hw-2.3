package org.skypro.skyshop;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.service.SearchEngine;
import org.skypro.skyshop.model.search.Searchable;

import java.util.UUID;


public class App {
    public static void main(String[] args) {
        SearchEngine searchEngine = new SearchEngine(5);

        searchEngine.add(new SimpleProduct("Ноутбук", 45499, UUID.randomUUID()));
        searchEngine.add(new SimpleProduct("Ноутбук", 454999, UUID.randomUUID()));

        searchEngine.add(new SimpleProduct("Смартфон", 31990, UUID.randomUUID()));
        searchEngine.add(new SimpleProduct("Планшет", 32490, UUID.randomUUID()));

        Article test = new Article("Как правильно выбрать ноутбук", "На какие критерии обратить внимание ...", UUID.randomUUID());
        searchEngine.add(test);
        searchEngine.add(new Article("Советы для пользователей смартфонов", "Совет 1: ...", UUID.randomUUID()));
        searchEngine.add(new Article("Планшет против Ноутбук", "Сегодня расскажем вам все за и против...", UUID.randomUUID()));
        searchEngine.add(new Article("Техническое обслуживание ноутбука", "В этой статье расскажем вам ...", UUID.randomUUID()));

        System.out.println("Количество добавленных элементов: " + searchEngine.catalog.size());

        System.out.println("=== Результаты поиска по запросу 'ноут'");
        Searchable[] results =searchEngine.search("ноут");

        for (Searchable item : results) {
            System.out.println(item.getSearchTerm());
        }
        System.out.println();

        System.out.println("=== Результаты поиска по запросу 'смарт' ");
        Searchable[] tipResults = searchEngine.search("смарт");

        for (Searchable item : tipResults) {
            System.out.println("- " + item.getSearchTerm());
        }
        System.out.println();


    }
}
