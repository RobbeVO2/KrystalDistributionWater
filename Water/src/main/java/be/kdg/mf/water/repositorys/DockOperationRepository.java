package be.kdg.mf.water.repositorys;

import be.kdg.mf.water.domain.DockOperation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DockOperationRepository extends JpaRepository<DockOperation, Long> {



}
