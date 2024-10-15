package be.kdg.mf.water.controllers.api;

import be.kdg.mf.water.domain.dto.PurchaseOrderDto;
import be.kdg.mf.water.services.PurchaseOrderService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PurchaseOrdersController {

    private final PurchaseOrderService purchaseOrderService;


    public PurchaseOrdersController(PurchaseOrderService purchaseOrderService) {
        this.purchaseOrderService = purchaseOrderService;
    }


    @PostMapping("/PurchaseOrder/Add")
    @ResponseStatus(HttpStatus.CREATED)
    public void addPurchaseOrder(@RequestBody @Valid PurchaseOrderDto purchaseOrderDto){
        purchaseOrderService.addPurchaseOrder(purchaseOrderDto);

    }

//    @PostMapping("/PurchaseOrder/Add")
//    @ResponseStatus(HttpStatus.CREATED)
//    public void addPurchaseOrders(@RequestBody @Valid List<PurchaseOrderDto> purchaseOrderDtos){
//        purchaseOrderService.addPurchaseOrder(purchaseOrderDtos);
//
//    }



}
