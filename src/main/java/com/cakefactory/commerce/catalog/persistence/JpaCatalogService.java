package com.cakefactory.commerce.catalog.persistence;

import java.util.stream.StreamSupport;
import java.util.stream.Collectors;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.cakefactory.commerce.catalog.CatalogService;
import com.cakefactory.commerce.catalog.Item;

@Component
@Primary
public class JpaCatalogService implements CatalogService {
    ItemRepository repo;

    JpaCatalogService(ItemRepository repo) {
        this.repo = repo;
    }
    
    @Override
    public Iterable<Item> getItems() {
        return StreamSupport.stream(repo.findAll().spliterator(), false)
                .map(this::toDomain)
                .toList();
    }


    private Item toDomain(ItemEntity e) {
        return new Item(e.title, e.price);
    }
}
