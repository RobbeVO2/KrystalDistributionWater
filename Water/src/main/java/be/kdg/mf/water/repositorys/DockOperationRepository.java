package be.kdg.mf.water.repositorys;

import be.kdg.mf.water.domain.DockOperation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DockOperationRepository extends JpaRepository<DockOperation, Long> {

    @Query("SELECT d FROM DockOperation d " +
            "JOIN FETCH d.inspectionOperation " +
            "JOIN FETCH d.bunkerOperation " +
            "WHERE d.ship.shipNumber = :shipNumber " +
            "ORDER BY d.arrivalTime DESC")
    List<DockOperation> findDockOperationByShip_ShipNumber(@Param("shipNumber") String shipNumber);



}
