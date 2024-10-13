package be.kdg.mf.water.repositorys;

import be.kdg.mf.water.domain.BunkerOperation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface BunkerOperationRepository extends JpaRepository<BunkerOperation, Long> {

    // Count the number of bunker operations between two times
    long countByStartTimeBetween(LocalDateTime today, LocalDateTime endOfDay);

    // Find the last bunker operation's end time on the given day
    @Query("SELECT MAX(b.EndTime) FROM BunkerOperation b WHERE b.startTime BETWEEN :today AND :endOfDay")
    Optional<LocalDateTime> findLastEndTime(LocalDateTime today, LocalDateTime endOfDay);

    // Find all BunkerOperations for today
    @Query("SELECT b FROM BunkerOperation b WHERE DATE(b.startTime) = :date")
    List<BunkerOperation> findByStartTimeDate(@Param("date") LocalDate date);

}
