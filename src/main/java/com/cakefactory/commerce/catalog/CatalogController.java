package com.cakefactory.commerce.catalog;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.ui.Model;

@Controller
public class CatalogController {
    private final CatalogService catalog;

    CatalogController(CatalogService catalogService) {
        this.catalog = catalogService;
    }

    @GetMapping("/")
    public ModelAndView home(Model model) {
        model.addAttribute("items", catalog.getItems());
        return new ModelAndView("catalog");
    }
}