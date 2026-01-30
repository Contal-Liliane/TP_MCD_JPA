package pharmacie.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import pharmacie.entity.Medicament;
import pharmacie.dao.UnitesParMedicament;

public interface MedicamentRepository extends JpaRepository<Medicament, Integer> {

    /**
     * Trouve un médicament à partir de son nom (unique)
     */
    Optional<Medicament> findByNom(String nom);

    /**
     * Trouve les médicaments disponibles
     */
    List<Medicament> findByIndisponibleFalse();

    /**
     * Diapo 51 :
     * Nombre d’unités commandées par médicament pour une catégorie
     */
    @Query("""
        SELECT m.nom AS nom, SUM(l.quantite) AS unites
        FROM LigneCommande l
        JOIN l.medicament m
        WHERE m.categorie.code = :codeCategorie
        GROUP BY m.nom
    """)
    List<UnitesParMedicament> medicamentsVendusParCategorie(Integer codeCategorie);

    /**
     * Médicaments disponibles à la commande pour une catégorie
     */
    @Query("""
        SELECT m FROM Medicament m
        WHERE m.categorie.code = :codeCategorie
        AND m.indisponible = false
        AND m.unitesEnStock >= m.unitesCommandees
    """)
    List<Medicament> findDisponiblesParCategorie(Integer codeCategorie);
}
