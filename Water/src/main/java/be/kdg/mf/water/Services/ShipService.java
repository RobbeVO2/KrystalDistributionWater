package be.kdg.mf.water.Services;

import be.kdg.mf.water.Domain.Ship;
import be.kdg.mf.water.Repository.ShipRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ShipService {

    private ShipRepository shipRepository;

    public ShipService(ShipRepository shipRepository) {
        this.shipRepository = shipRepository;
    }


    public List<Ship> getAllShips() {
        return shipRepository.findAll();
    }

    public Optional<Ship> getShipWithDetails(String shipNumber) {
        return Optional.ofNullable(shipRepository.findShipWithPurchaseOrderAndDockOperation(shipNumber).orElse(null));
    }

    public void addShip(Ship ship) {
        shipRepository.save(ship);
    }
}
