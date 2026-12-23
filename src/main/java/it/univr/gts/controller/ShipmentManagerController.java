package it.univr.gts.controller;

import it.univr.gts.repository.ProductCategoryRepository;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/ShipmentManager")
public class ShipmentManagerController {

    @Autowired
    private ProductCategoryRepository categoryRepo;

    @GetMapping("/Dashboard")
    public String dashboard(Model model, Principal principal) { // il parametro Principal rappresenta l'utente autenticato
        String username = principal.getName(); // già in sessione, nessuna query al DB
        model.addAttribute("username", username);
        return "ShipmentManager/Dashboard";
    }
    @GetMapping("/CreateShipment")
    public String createShipment(Model model) {
        model.addAttribute("categories", categoryRepo.findAll());
        return "ShipmentManager/CreateShipment";
    }
}