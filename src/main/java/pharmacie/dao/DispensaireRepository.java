package pharmacie.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import pharmacie.entity.Dispensaire;

import java.util.List;

public interface DispensaireRepository extends JpaRepository<Dispensaire, Integer> {

    List<Dispensaire> findByRegionNom(String nomRegion);
}
