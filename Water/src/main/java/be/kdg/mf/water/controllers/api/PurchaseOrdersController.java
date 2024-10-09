package be.kdg.mf.water.controllers.api;

import be.kdg.mf.water.domain.dto.PurchaseOrderDto;
import be.kdg.mf.water.services.PurchaseOrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class PurchaseOrdersController {

    private PurchaseOrderService purchaseOrderService;


    public PurchaseOrdersController(PurchaseOrderService purchaseOrderService) {
        this.purchaseOrderService = purchaseOrderService;
    }


    @PostMapping("/Add-PurchaseOrder")
    @ResponseStatus(HttpStatus.CREATED)
    public void addPurchaseOrder(@RequestBody @Valid PurchaseOrderDto purchaseOrderDto){
        purchaseOrderService.addPurchaseOrder(purchaseOrderDto);



    }




}
