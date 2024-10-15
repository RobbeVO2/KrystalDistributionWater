package be.kdg.mf.water.services;

import be.kdg.mf.water.controllers.api.PurchaseOrdersController;
import be.kdg.mf.water.domain.*;
import be.kdg.mf.water.domain.dto.OrderLineDto;
import be.kdg.mf.water.domain.dto.PurchaseOrderDto;
import be.kdg.mf.water.repositorys.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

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
            Optional<CustomerParty> customerPartyOptional = customerPartyRepository.findByNameAndAddress(purchaseOrderDto.getCustomerPartyName(), purchaseOrderDto.getCustomerPartyAddress());
            CustomerParty customerParty = null;
            SellerParty sellerParty = null;
            ArrayList<OrderLine> orderLines = new ArrayList<>();
            if (customerPartyOptional.isEmpty()) {
                customerParty = new CustomerParty();
                customerParty.setName(purchaseOrderDto.getCustomerPartyName());
                customerParty.setAddress(purchaseOrderDto.getCustomerPartyAddress());
                customerPartyRepository.save(customerParty);
            } else {
                customerParty = customerPartyOptional.get();
            }


            Optional<SellerParty> sellerPartyOptional = sellerPartyRepository.findByNameAndAddress(purchaseOrderDto.getSellerPartyName(), purchaseOrderDto.getSellerPartyAddress());
            if (sellerPartyOptional.isEmpty()) {
                throw new Exception("SellerParty not found");
            }

            sellerParty = sellerPartyOptional.get();

            Optional<Ship> shipOptional = shipRepository.findByShipNumber(purchaseOrderDto.getShipNumber());

            if (shipOptional.isEmpty()) {
                throw new Exception("Ship not found");
            }

            Ship ship = shipOptional.get();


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


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

//    @Transactional
//    public void addPurchaseOrders(List<PurchaseOrderDto> purchaseOrderDto) {
//
//        try {
//            Optional<CustomerParty> customerPartyOptional = customerPartyRepository.findByNameAndAddress(purchaseOrderDto.getCustomerPartyName(), purchaseOrderDto.getCustomerPartyAddress());
//            CustomerParty customerParty = null;
//            SellerParty sellerParty = null;
//            ArrayList<OrderLine> orderLines = new ArrayList<>();
//            if (customerPartyOptional.isEmpty()) {
//                customerParty = new CustomerParty();
//                customerParty.setName(purchaseOrderDto.getCustomerPartyName());
//                customerParty.setAddress(purchaseOrderDto.getCustomerPartyAddress());
//                customerPartyRepository.save(customerParty);
//            } else {
//                customerParty = customerPartyOptional.get();
//            }
//
//
//            Optional<SellerParty> sellerPartyOptional = sellerPartyRepository.findByNameAndAddress(purchaseOrderDto.getSellerPartyName(), purchaseOrderDto.getSellerPartyAddress());
//            if (sellerPartyOptional.isEmpty()) {
//                throw new Exception("SellerParty not found");
//            }
//
//            sellerParty = sellerPartyOptional.get();
//
//            Optional<Ship> shipOptional = shipRepository.findByShipNumber(purchaseOrderDto.getShipNumber());
//
//            if (shipOptional.isEmpty()) {
//                throw new Exception("Ship not found");
//            }
//
//            Ship ship = shipOptional.get();
//
//
//            List<OrderLineDto> orderLineDtos = purchaseOrderDto.getOrderLines();
//            for (OrderLineDto orderLineDto : orderLineDtos) {
//                // Retrieve the material based on materialType
//                Optional<Material> materialOptional = materialRepository.findByMaterialType(orderLineDto.getMaterialType());
//                if (materialOptional.isEmpty()) {
//                    throw new Exception("Material not found for type: " + orderLineDto.getMaterialType());
//                } else {
//                    Material material = materialOptional.get();
//                    OrderLine orderLine = new OrderLine();
//                    orderLine.setMaterial(material);
//                    orderLine.setQuantity(orderLineDto.getQuantity());
//                    orderLines.add(orderLine);
//                    orderLineRepository.save(orderLine);
//
//                }
//            }
//
//            PurchaseOrder purchaseOrder = new PurchaseOrder();
//            purchaseOrder.setCustomerParty(customerParty);
//            purchaseOrder.setSellerParty(sellerParty);
//            purchaseOrder.setShip(ship);
//            purchaseOrder.setOrderLines(orderLines);
//            purchaseOrder.setPoNr(purchaseOrderDto.getPoNr());
//
//            var purchaseOrders = ship.getPurchaseOrders();
//            purchaseOrders.add(purchaseOrder);
//            purchaseOrderRepository.save(purchaseOrder);
//            shipRepository.save(ship);
//
//
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//    }
}
