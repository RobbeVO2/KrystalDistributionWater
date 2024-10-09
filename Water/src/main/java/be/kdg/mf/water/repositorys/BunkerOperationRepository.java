package be.kdg.mf.water.repositorys;

import be.kdg.mf.water.domain.BunkerOperation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BunkerOperationRepository extends JpaRepository<BunkerOperation, Long> {

}
