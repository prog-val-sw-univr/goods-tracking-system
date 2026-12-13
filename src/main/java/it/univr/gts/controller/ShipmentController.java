package it.univr.gts.controller;

import it.univr.gts.repository.TipologiaMerceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ShipmentController {

    @Autowired
    private ProductcategoryRepository categoryRepo;

    @RequestMapping("/create-shipment")
    public String showCreateShipment(Model model) {
        model.addAttribute("category", categoryRepo.findAll());
        return "CreateShipment";
    }
}