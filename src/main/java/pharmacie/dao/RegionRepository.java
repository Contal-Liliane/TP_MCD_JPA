package pharmacie.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import pharmacie.entity.Region;

public interface RegionRepository extends JpaRepository<Region, Integer> {
}
