package be.kdg.mf.water.services;


import be.kdg.mf.water.domain.*;
import be.kdg.mf.water.domain.dto.OrderLineDto;
import be.kdg.mf.water.domain.dto.PurchaseOrderDto;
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
            log.info("Looking if customerParty exists");
            Optional<CustomerParty> customerPartyOptional = customerPartyRepository.findByNameAndAddress(purchaseOrderDto.getCustomerPartyName(), purchaseOrderDto.getCustomerPartyAddress());
            CustomerParty customerParty = null;
            SellerParty sellerParty = null;
            ArrayList<OrderLine> orderLines = new ArrayList<>();
            if (customerPartyOptional.isEmpty()) {
                log.info("CustomerParty not found, creating new one");
                customerParty = new CustomerParty();
                customerParty.setName(purchaseOrderDto.getCustomerPartyName());
                customerParty.setAddress(purchaseOrderDto.getCustomerPartyAddress());
                customerPartyRepository.save(customerParty);
            } else {
                log.info("CustomerParty found");
                customerParty = customerPartyOptional.get();
            }


            log.info("Looking if sellerParty exists");
            Optional<SellerParty> sellerPartyOptional = sellerPartyRepository.findByNameAndAddress(purchaseOrderDto.getSellerPartyName(), purchaseOrderDto.getSellerPartyAddress());
            if (sellerPartyOptional.isEmpty()) {
                throw new Exception("SellerParty not found");
            }

            sellerParty = sellerPartyOptional.get();

            log.info("retrieving the ship");
            Optional<Ship> shipOptional = shipRepository.findByShipNumber(purchaseOrderDto.getShipNumber());

            if (shipOptional.isEmpty()) {
                throw new Exception("Ship not found");
            }

            Ship ship = shipOptional.get();


            log.info("Creating orderlines");
            List<OrderLineDto> orderLineDtos = purchaseOrderDto.getOrderLines();
            for (OrderLineDto orderLineDto : orderLineDtos) {
                // Retrieve the material based on materialType
                Optional<Material> materialOptional = materialRepository.findByMaterialType(orderLineDto.getMaterialType());
                if (materialOptional.isEmpty()) {
                    throw new Exception("Material not found for type: " + orderLineDto.getMaterialType());
                } else {
                    Material material = materialOptional.get();
                    OrderLine orderLine = new OrderLine();
                    orderLine.setMaterial(material);
                    orderLine.setQuantity(orderLineDto.getQuantity());
                    orderLines.add(orderLine);
                    orderLineRepository.save(orderLine);

                }
            }

            log.info("Creating purchase order");
            PurchaseOrder purchaseOrder = new PurchaseOrder();
            purchaseOrder.setCustomerParty(customerParty);
            purchaseOrder.setSellerParty(sellerParty);
            purchaseOrder.setShip(ship);
            purchaseOrder.setOrderLines(orderLines);
            purchaseOrder.setPoNr(purchaseOrderDto.getPoNr());

            var purchaseOrders = ship.getPurchaseOrders();
            purchaseOrders.add(purchaseOrder);
            purchaseOrderRepository.save(purchaseOrder);
            shipRepository.save(ship);
            log.info("Purchase successfully added");

        } catch (Exception e) {
            log.error("Error adding purchase order: {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }

}
