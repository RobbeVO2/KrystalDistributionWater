package be.kdg.mf.water.repositorys;

import be.kdg.mf.water.domain.InspectionOperation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InspectionOperationRepository extends JpaRepository<InspectionOperation, Long> {

    // Query for open inspections
    @Query("SELECT io FROM InspectionOperation io WHERE io.endTime IS NULL OR io.endTime > CURRENT_TIMESTAMP")
    List<InspectionOperation> findOpenInspectionOperations();

    // Query for completed inspections
    @Query("SELECT io FROM InspectionOperation io WHERE io.endTime IS NOT NULL AND io.endTime <= CURRENT_TIMESTAMP")
    List<InspectionOperation> findCompletedInspectionOperations();

}
