package be.kdg.mf.water.repositorys;

import be.kdg.mf.water.domain.InspectionOperation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InspectionOperationRepository extends JpaRepository<InspectionOperation, Long> {



}
