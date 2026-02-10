package com.cakefactory.commerce.catalog;
import java.math.BigDecimal;
import java.util.Arrays;

import org.springframework.stereotype.Component;

// @Component
public class InMemoryCatalogService implements CatalogService {
    private Item[] items;
    
    public InMemoryCatalogService(){
        Item item1 = new Item("Item1", BigDecimal.valueOf(1000.1));
        Item item2 = new Item("Item2", BigDecimal.valueOf(2000.2));
        Item item3 = new Item("Item3", BigDecimal.valueOf(3000.3));
        Item item5 = new Item("Item5", BigDecimal.valueOf(5000.5));

        items = new Item[] {item1, item2, item3, item5};
    }

    public Iterable<Item> getItems(){
        return Arrays.asList(items);
    }
}
