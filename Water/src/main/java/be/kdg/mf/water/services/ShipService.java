package be.kdg.mf.water.services;


import be.kdg.mf.water.domain.BunkerOperation;
import be.kdg.mf.water.domain.DockOperation;
import be.kdg.mf.water.domain.InspectionOperation;
import be.kdg.mf.water.domain.Ship;
import be.kdg.mf.water.domain.dto.ShipDto;
import be.kdg.mf.water.repositorys.BunkerOperationRepository;
import be.kdg.mf.water.repositorys.DockOperationRepository;
import be.kdg.mf.water.repositorys.InspectionOperationRepository;
import be.kdg.mf.water.repositorys.ShipRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ShipService {

    private final ShipRepository shipRepository;
    private final DockOperationRepository dockOperationRepository;

    private final InspectionOperationRepository inspectionOperationRepository;

    private final BunkerOperationRepository bunkerOperationRepository;

    public ShipService(ShipRepository shipRepository, DockOperationRepository dockOperationRepository, InspectionOperationRepository inspectionOperationRepository, BunkerOperationRepository bunkerOperationRepository) {
        this.shipRepository = shipRepository;
        this.dockOperationRepository = dockOperationRepository;
        this.inspectionOperationRepository = inspectionOperationRepository;
        this.bunkerOperationRepository = bunkerOperationRepository;
    }

    @Transactional
    public void addShipAndDockOperation(ShipDto shipDto) throws Exception {

        try {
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

            BunkerOperation bunkerOperation = new BunkerOperation();
            bunkerOperationRepository.save(bunkerOperation);  // Save the new BunkerOperation
            InspectionOperation inspectionOperation = new InspectionOperation();
            inspectionOperationRepository.save(inspectionOperation);  // Save the new InspectionOperation
            dockOperation.setBunkerOperation(bunkerOperation);  // Create associated BunkerOperation
            dockOperation.setInspectionOperation(inspectionOperation);  // Create associated InspectionOperation

            dockOperationRepository.save(dockOperation);  // Save the new DockOperation
        } catch (Exception e) {
            e.printStackTrace();
        }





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
