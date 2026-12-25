package com.kanha.coldtrack;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.Instant;
@RestController
public class HelloController {
    private final ReadingRepository repository;
    public  HelloController(ReadingRepository repository){
        this.repository=repository;
    }



    @GetMapping("/hello")
    public String hello(){
        return "Coldtrack is alive";
    }
@GetMapping("/test-save")
    public String testSave(){
        repository.save(new Reading(Zone.Fridge, 3.8, Instant.now()));
        return "Saved! Total readings: "+ repository.count();

}




}
