package be.kdg.mf.water.services;


import be.kdg.mf.water.domain.*;
import be.kdg.mf.water.domain.dto.OrderLineDto;
import be.kdg.mf.water.domain.dto.PurchaseOrderDto;
import be.kdg.mf.water.exceptions.CustomerPartyNotFoundException;
import be.kdg.mf.water.exceptions.MaterialNotFoundException;
import be.kdg.mf.water.exceptions.SellerPartyNotFoundException;
import be.kdg.mf.water.exceptions.ShipNotFoundException;
import be.kdg.mf.water.repositorys.*;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class PurchaseOrderService {

    private final CustomerPartyRepository customerPartyRepository;

    private final SellerPartyRepository sellerPartyRepository;
    private final PurchaseOrderRepository purchaseOrderRepository;

    private final ShipRepository shipRepository;

    private final OrderLineRepository orderLineRepository;

    private final MaterialRepository materialRepository;


    public PurchaseOrderService(CustomerPartyRepository customerPartyRepository, SellerPartyRepository sellerPartyRepository, PurchaseOrderRepository purchaseOrderRepository, ShipRepository shipRepository, OrderLineRepository orderLineRepository, MaterialRepository materialRepository) {
        this.customerPartyRepository = customerPartyRepository;
        this.sellerPartyRepository = sellerPartyRepository;
        this.purchaseOrderRepository = purchaseOrderRepository;
        this.shipRepository = shipRepository;
        this.orderLineRepository = orderLineRepository;
        this.materialRepository = materialRepository;
    }

    @Transactional
    public void addPurchaseOrder(PurchaseOrderDto purchaseOrderDto) {
        try {
            log.info("Adding purchase order for ship: {}", purchaseOrderDto.getShipNumber());

            // Retrieve or create customer party
            CustomerParty customerParty = getOrCreateCustomerParty(purchaseOrderDto);

            // Retrieve seller party
            SellerParty sellerParty = getSellerParty(purchaseOrderDto);

            // Retrieve ship
            Ship ship = getShip(purchaseOrderDto);

            // Create order lines
            List<OrderLine> orderLines = createOrderLines(purchaseOrderDto);

            // Create and save purchase order
            savePurchaseOrder(purchaseOrderDto, customerParty, sellerParty, ship, orderLines);

            log.info("Purchase order successfully added");

        } catch (CustomerPartyNotFoundException | SellerPartyNotFoundException | ShipNotFoundException |
                 MaterialNotFoundException e) {
            log.error("Error adding purchase order: {}", e.getMessage());
            throw e;
        }
    }

    private CustomerParty getOrCreateCustomerParty(PurchaseOrderDto purchaseOrderDto) {
        log.info("Looking if customerParty exists");
        Optional<CustomerParty> customerPartyOptional = customerPartyRepository.findByNameAndAddress(
                purchaseOrderDto.getCustomerPartyName(), purchaseOrderDto.getCustomerPartyAddress());

        if (customerPartyOptional.isEmpty()) {
            log.info("CustomerParty not found, creating new one");
            CustomerParty customerParty = new CustomerParty();
            customerParty.setName(purchaseOrderDto.getCustomerPartyName());
            customerParty.setAddress(purchaseOrderDto.getCustomerPartyAddress());
            customerPartyRepository.save(customerParty);
            return customerParty;
        } else {
            log.info("CustomerParty found");
            return customerPartyOptional.get();
        }
    }

    private SellerParty getSellerParty(PurchaseOrderDto purchaseOrderDto) {
        log.info("Looking if sellerParty exists");
        Optional<SellerParty> sellerPartyOptional = sellerPartyRepository.findByNameAndAddress(
                purchaseOrderDto.getSellerPartyName(), purchaseOrderDto.getSellerPartyAddress());

        if (sellerPartyOptional.isEmpty()) {
            throw new SellerPartyNotFoundException("SellerParty not found with name: " +
                    purchaseOrderDto.getSellerPartyName() + " and address: " + purchaseOrderDto.getSellerPartyAddress());
        }

        return sellerPartyOptional.get();
    }

    private Ship getShip(PurchaseOrderDto purchaseOrderDto) {
        log.info("Retrieving the ship");
        Optional<Ship> shipOptional = shipRepository.findByShipNumber(purchaseOrderDto.getShipNumber());

        if (shipOptional.isEmpty()) {
            throw new ShipNotFoundException("Ship not found with number: " + purchaseOrderDto.getShipNumber());
        }

        return shipOptional.get();
    }

    private List<OrderLine> createOrderLines(PurchaseOrderDto purchaseOrderDto) {
        log.info("Creating order lines");
        List<OrderLineDto> orderLineDtos = purchaseOrderDto.getOrderLines();
        List<OrderLine> orderLines = new ArrayList<>();

        for (OrderLineDto orderLineDto : orderLineDtos) {
            Optional<Material> materialOptional = materialRepository.findByMaterialType(orderLineDto.getMaterialType());

            if (materialOptional.isEmpty()) {
                throw new MaterialNotFoundException("Material not found for type: " + orderLineDto.getMaterialType());
            } else {
                Material material = materialOptional.get();
                OrderLine orderLine = new OrderLine();
                orderLine.setMaterial(material);
                orderLine.setQuantity(orderLineDto.getQuantity());
                orderLines.add(orderLine);
                orderLineRepository.save(orderLine);
            }
        }

        return orderLines;
    }

    private void savePurchaseOrder(PurchaseOrderDto purchaseOrderDto, CustomerParty customerParty, SellerParty sellerParty, Ship ship, List<OrderLine> orderLines) {
        log.info("Creating purchase order");
        PurchaseOrder purchaseOrder = new PurchaseOrder();
        purchaseOrder.setCustomerParty(customerParty);
        purchaseOrder.setSellerParty(sellerParty);
        purchaseOrder.setShip(ship);
        purchaseOrder.setOrderLines(orderLines);
        purchaseOrder.setPoNr(purchaseOrderDto.getPoNr());

        ship.getPurchaseOrders().add(purchaseOrder);

        purchaseOrderRepository.save(purchaseOrder);
        shipRepository.save(ship);
    }


}
