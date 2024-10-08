package be.kdg.mf.water.services;


import be.kdg.mf.water.domain.BunkerOperation;
import be.kdg.mf.water.domain.DockOperation;
import be.kdg.mf.water.domain.InspectionOperation;
import be.kdg.mf.water.domain.Ship;
import be.kdg.mf.water.domain.dto.ShipDto;
import be.kdg.mf.water.repositorys.DockOperationRepository;
import be.kdg.mf.water.repositorys.ShipRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ShipService {

    private final ShipRepository shipRepository;
    private final DockOperationRepository dockOperationRepository;

    public ShipService(ShipRepository shipRepository, DockOperationRepository dockOperationRepository) {
        this.shipRepository = shipRepository;
        this.dockOperationRepository = dockOperationRepository;
    }

    public void addShipAndDockOperation(ShipDto shipDto) throws Exception {
        // Check if ship exists
        //Optional<Ship> shipOptional = shipRepository.findById(shipDto.getShipNumber());
        Optional<Ship> shipOptional = shipRepository.findShipWithPurchaseOrderAndDockOperation(shipDto.getShipNumber());
        if (shipOptional.isEmpty()) {
            throw new Exception("Ship not found");
        }

        Ship ship = shipOptional.get();



        // Check if the ship has the PurchaseOrder with the given PONumber
        boolean hasPurchaseOrder = ship.getPurchaseOrders().stream()
                .anyMatch(po -> po.getPoNr().equals(shipDto.getPoNr()));

        if (!hasPurchaseOrder) {
            throw new Exception("Purchase Order not found for the given ship");
        }

        // Create DockOperation and associated operations
        DockOperation dockOperation = new DockOperation();
        dockOperation.setShip(ship);  // Assuming a bidirectional relationship
        dockOperation.setBunkerOperation(new BunkerOperation());  // Create associated BunkerOperation
        dockOperation.setInspectionOperation(new InspectionOperation());  // Create associated InspectionOperation

        dockOperationRepository.save(dockOperation);  // Save the new DockOperation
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
