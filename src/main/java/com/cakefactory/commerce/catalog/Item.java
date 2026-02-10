package com.cakefactory.commerce.catalog;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class Item {
    private final String title;
    private final BigDecimal price;
}
