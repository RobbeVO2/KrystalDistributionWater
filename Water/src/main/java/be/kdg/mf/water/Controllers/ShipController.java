package be.kdg.mf.water.Controllers;

import be.kdg.mf.water.Services.ShipService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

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

    @GetMapping("/registerShip")
    public String registerShip() {
        return "registerShip";
    }
}
