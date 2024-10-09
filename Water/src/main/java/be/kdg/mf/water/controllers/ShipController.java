package be.kdg.mf.water.controllers;

import be.kdg.mf.water.domain.Ship;
import be.kdg.mf.water.domain.dto.ShipDto;
import be.kdg.mf.water.services.ShipService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.Optional;

@Controller
public class ShipController {

    private final ShipService shipService;


    public ShipController(ShipService shipService) {
        this.shipService = shipService;
    }

    @GetMapping("/ships")
    public ModelAndView getShips() {
        ModelAndView modelAndView = new ModelAndView("ships"); // the html file to be used
        modelAndView.addObject("shipsData", shipService.getAllShips());
        return modelAndView;
    }

    @GetMapping("/ships/{shipNumber}")
    public String getShipDetails(@PathVariable String shipNumber, Model model) {
        Optional<Ship> shipOptional = shipService.getShipWithDetails(shipNumber);
        if (shipOptional.isPresent()) {
            model.addAttribute("ship", shipOptional.get());
        } else {
            // handle ship not found
            return "errorPage";
        }
        return "shipDetails";
    }



    @GetMapping("/add-ship")
    public String registerShip(Model model) {
        model.addAttribute("shipDto", new ShipDto());
        return "registerShip";
    }
    @Transactional
    @PostMapping("/add-ship")
    public String addShip(@ModelAttribute("shipDto") @Valid ShipDto shipDto, BindingResult errors) {
        if (errors.hasErrors()) {
            return "registerShip";
        }
        try {
            shipService.addShipAndDockOperation(shipDto);  // New service method to handle the logic
            return "redirect:/ships";  // Redirect to the ship list
        } catch (Exception e) {
            // Handle any exception (e.g., ship or purchase order not found)
            return "errorPage";  // You can return an error page or handle the error more specifically
        }
    }
}
