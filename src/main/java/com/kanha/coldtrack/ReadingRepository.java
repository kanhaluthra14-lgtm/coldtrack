package com.kanha.coldtrack;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.Instant;
import java.util.List;
public interface ReadingRepository extends JpaRepository<Reading, Long> {

    List<Reading>findByZoneAndRecordedAtAfterOrderByRecordedAtAsc(Zone zone, Instant after);
}
