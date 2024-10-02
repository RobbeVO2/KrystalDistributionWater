package be.kdg.mf.water.Repository;

import be.kdg.mf.water.Domain.Ship;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ShipRepository extends JpaRepository<Ship,String> {

    @Query("SELECT s FROM Ship s LEFT JOIN FETCH s.purchaseOrders po LEFT JOIN FETCH s.dockOperations do WHERE s.shipNumber = :shipNumber")
    Optional<Ship> findShipWithPurchaseOrderAndDockOperation(@Param("shipNumber") String shipNumber);


}
