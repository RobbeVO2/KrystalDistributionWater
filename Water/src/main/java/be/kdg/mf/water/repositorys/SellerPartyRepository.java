package be.kdg.mf.water.repositorys;

import be.kdg.mf.water.domain.SellerParty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface SellerPartyRepository extends JpaRepository<SellerParty, UUID> {


    Optional<SellerParty> findByNameAndAddress(String sellerPartyName, String sellerPartyAddress);
}

