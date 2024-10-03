package be.kdg.mf.water.controllers;

import be.kdg.mf.water.domain.Ship;
import be.kdg.mf.water.services.ShipService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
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
    public String registerShip() {
        return "registerShip";
    }

    @PostMapping
    public String addShip(Ship ship) {
        shipService.addShip(ship);
        return "redirect:/ships";
    }
}
