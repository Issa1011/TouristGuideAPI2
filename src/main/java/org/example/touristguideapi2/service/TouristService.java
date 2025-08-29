package org.example.touristguideapi2.service;

import org.example.touristguideapi2.model.TouristAttraction;
import org.example.touristguideapi2.repository.TouristRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class TouristService {
    private final TouristRepository repository;

    public TouristService(TouristRepository repository){
        this.repository = repository;
    }

    public List<TouristAttraction> getAll(){
        return repository.findAll();
    }

    public TouristAttraction getByName(String name){
        return repository.findByName(name);
    }

    //De nedenstående reguest bruger metoderne, som vi lavede i vores TouristRepository:
    public TouristAttraction addAttraction(TouristAttraction attraction){
        return repository.add(attraction);
    }

    public TouristAttraction updateAttraction(String name, TouristAttraction updated){
        return repository.update(name,updated);
        
    }

    public boolean delete(String name){
        return repository.delete(name);
    }





}

