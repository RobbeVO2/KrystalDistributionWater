package be.kdg.mf.water.repositorys;

import be.kdg.mf.water.domain.CustomerParty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CustomerPartyRepository extends JpaRepository<CustomerParty, UUID> {

    Optional<CustomerParty> findByNameAndAddress(String name, String address);

}
