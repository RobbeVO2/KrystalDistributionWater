package be.kdg.mf.water.repositorys;

import be.kdg.mf.water.domain.BunkerOperation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface BunkerOperationRepository extends JpaRepository<BunkerOperation, Long> {

    // 1. Count the number of bunker operations between two times
    long countByStartTimeBetween(LocalDateTime today, LocalDateTime endOfDay);

    // 2. Find the last bunker operation's end time on the given day
    @Query("SELECT MAX(b.EndTime) FROM BunkerOperation b WHERE b.startTime BETWEEN :today AND :endOfDay")
    Optional<LocalDateTime> findLastEndTime(LocalDateTime today, LocalDateTime endOfDay);

    // Find all BunkerOperations for today
    List<BunkerOperation> findByStartTimeBetween(LocalDateTime start, LocalDateTime end);

}
