package be.kdg.mf.water.controllers.api;

import be.kdg.mf.water.domain.dto.PurchaseOrderDto;
import be.kdg.mf.water.services.PurchaseOrderService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api")
public class PurchaseOrdersController {

    private final PurchaseOrderService purchaseOrderService;


    public PurchaseOrdersController(PurchaseOrderService purchaseOrderService) {
        this.purchaseOrderService = purchaseOrderService;
    }


    @PostMapping("/PurchaseOrder")
    @PreAuthorize("hasAuthority('admin')")
    @ResponseStatus(HttpStatus.CREATED)
    public void addPurchaseOrder(@RequestBody @Valid PurchaseOrderDto purchaseOrderDto) {
        log.info("Successfully received request to add purchase order");
        purchaseOrderService.addPurchaseOrder(purchaseOrderDto);

    }

    @PostMapping("/PurchaseOrders")
    @PreAuthorize("hasAuthority('admin')")
    @ResponseStatus(HttpStatus.CREATED)
    public void addPurchaseOrders(@RequestBody @Valid List<PurchaseOrderDto> purchaseOrderDtos) {
        log.info("Successfully received request to add purchase orders");
        for (PurchaseOrderDto purchaseOrderDto : purchaseOrderDtos) {
            purchaseOrderService.addPurchaseOrder(purchaseOrderDto);

        }

    }


}
