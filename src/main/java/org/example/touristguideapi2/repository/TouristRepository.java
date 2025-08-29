package org.example.touristguideapi2.repository;

import org.example.touristguideapi2.model.TouristAttraction;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository()
public class TouristRepository {
    // Liste til at gemme attraktionerne:
    private final List<TouristAttraction> attractions = new ArrayList<>();

    public TouristRepository() {
        attractions.add(new TouristAttraction("Tivoli", "Midt i københavn"));
        attractions.add(new TouristAttraction("Lillehavfrue", "Midt i københavn"));
    }

    public List<TouristAttraction> findAll() {
        return attractions;
    }


    // CRUD-metoder
    public TouristAttraction findByName(String name) {
        for (TouristAttraction attraction : attractions) {
            if (attraction.getName().equalsIgnoreCase(name)) {
                return attraction;
            }
        }
        return null;
    }

    public TouristAttraction add(TouristAttraction attraction) {
        attractions.add(attraction);
        return attraction;

    }

    // 0pdatere eksisterende attraction;
    public TouristAttraction update(String name, TouristAttraction updated) {
        for (TouristAttraction attraction : attractions) {
            if (attraction.getName().equalsIgnoreCase(name)) {
                attraction.setName(updated.getName());
                attraction.setDescription(updated.getDescription());
                return attraction;
            }
        }
        return null;
    }

    //Sletter en eksisterende attraktion:
    public boolean delete(String name){
        for (int i = 0; i < attractions.size(); i++) {
            TouristAttraction attraction = attractions.get(i);
            if (attraction.getName().equalsIgnoreCase(name));
            attractions.remove(i);
            return true;

        }
        return false;
    }


}


