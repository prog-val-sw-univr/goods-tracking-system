package it.univr.gts.controller;

import it.univr.gts.repository.ProductCategoryRepository;
import it.univr.gts.model.ProductCategory;

import java.util.LinkedList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ShipmentController {

    @Autowired
    private ProductCategoryRepository categoryRepo;

    @RequestMapping("/create-shipment")
    public String showCreateShipment(Model model) {
        List<ProductCategory> categories = new LinkedList<>();
        for (ProductCategory category : categoryRepo.findAll()) {
            categories.add(category);
        }
        model.addAttribute("tipologie", categories);
        return "CreateShipment";
    }
}