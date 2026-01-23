package com.cakefactory.commerce;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.ui.Model;

@Controller
public class CatalogController {
    private CatalogService catalog = new InMemoryCatalogService();

    @GetMapping(value = { "/", "/index" })
    public ModelAndView home(Model model) {
        model.addAttribute("items", catalog.getItems());
        return new ModelAndView("catalog");
    }
}