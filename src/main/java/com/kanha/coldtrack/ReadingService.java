package com.kanha.coldtrack;
import org.springframework.stereotype.Service;
import java.time.Duration;
import java.time.Instant;
import java.util.List;


@Service
public class ReadingService {
    private final ReadingRepository repository;
    public ReadingService(ReadingRepository repository){
        this.repository=repository;
    }

    public Reading addReading(Zone zone, Double temperatureC){

        Reading reading = new Reading(zone, temperatureC, Instant.now());
        return repository.save(reading);

    }

public List<Reading> recentReadings(Zone zone, int minutes){
        Instant since = Instant.now().minus(Duration.ofMinutes(minutes));
        return repository.findByZoneAndRecordedAtAfterOrderByRecordedAtAsc(zone, since);
}




}

