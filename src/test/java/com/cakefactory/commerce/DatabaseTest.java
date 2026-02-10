package com.cakefactory.commerce;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import com.cakefactory.commerce.catalog.Item;
import com.cakefactory.commerce.catalog.persistence.ItemRepository;
import com.cakefactory.commerce.catalog.persistence.JpaCatalogService;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
@Import(JpaCatalogService.class)
public class DatabaseTest {

    @Autowired
    private JpaCatalogService catalogService;

    @Autowired
    private ItemRepository itemRepository;

    @Test
    public void testDatabaseConnection() {
        assertTrue(itemRepository.count() > 0, "data?");
        Iterable<Item> items = catalogService.getItems();
        assertTrue(items.iterator().hasNext(), "Catalog has items?");
    }
}
