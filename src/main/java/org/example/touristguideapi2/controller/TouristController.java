package org.example.touristguideapi2.controller;

import org.example.touristguideapi2.model.TouristAttraction;
import org.example.touristguideapi2.service.TouristService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("attractions")
public class TouristController {
    private final TouristService service;

    public TouristController(TouristService service){
        this.service = service;
    }

    // Henter alle vores attraktioner:
    @GetMapping
    public ResponseEntity<List<TouristAttraction>> getAll(){
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{name}")
    public ResponseEntity<TouristAttraction> getOne(@PathVariable String name){
        TouristAttraction attraction = service.getByName(name);
        if(attraction == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(attraction);
    }

 /*   @PostMapping
    public ResponseEntity<TouristAttraction> add(RequestBody TouristAttraction){

    }


  */

}
