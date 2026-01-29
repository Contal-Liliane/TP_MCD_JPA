package pharmacie.dao;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pharmacie.entity.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class RepositoryCustomMethodsTest {

    @Autowired
    private CategorieRepository categorieRepository;
    @Autowired
    private MedicamentRepository medicamentRepository;
    @Autowired
    private CommandeRepository commandeRepository;

    @Autowired
    private DispensaireRepository dispensaireRepository;

    @Autowired
    private RegionRepository regionRepository;


    @Test // Ce test se base uniquement sur les données définies dans data.sql
    public void testMedicamentCustomMethods() {
        Medicament indisponible = medicamentRepository.findByNom("Lévofloxacine 500mg").orElseThrow();
        Medicament disponible   = medicamentRepository.findByNom("Doliprane Effervescent 1g").orElseThrow();

        // Trouve tous les médicaments disponibles
        List<Medicament> disponibles = medicamentRepository.findByIndisponibleFalse();

        assertTrue(disponibles.contains(disponible));
        assertFalse(disponibles.contains(indisponible));
        assertFalse(disponibles.isEmpty());
    }

    @Test // Ce test crée les enregistrements nécessaires
    public void testCategorieCustomMethods() {
        Categorie c1 = new Categorie();
        c1.setLibelle("AnalgesiquesTest");
        categorieRepository.save(c1);

        Categorie c2 = new Categorie();
        c2.setLibelle("AntibiotiquesTest");
        categorieRepository.save(c2);

        // findByLibelle
        Categorie found = categorieRepository.findByLibelle("AnalgesiquesTest");
        assertNotNull(found);
        assertEquals("AnalgesiquesTest", found.getLibelle());

        // findByLibelleContaining
        List<Categorie> list = categorieRepository.findByLibelleContaining("iquesTest");
        assertEquals(2, list.size());
        assertTrue(list.stream().anyMatch(cat -> cat.getLibelle().equals("AntibiotiquesTest")));
        assertTrue(list.stream().anyMatch(cat -> cat.getLibelle().equals("AnalgesiquesTest")));
    }

    @Test // Test de la méthode findByDateCommandeAfter
    public void testCommandeAfterDate() {
        // Les données de data.sql ne contiennent pas de commandes par défaut
        // On vérifie donc d'abord que c'est vide pour une date future
        List<Commande> futures = commandeRepository.findByDateCommandeAfter(LocalDate.now().plusDays(1));
        assertTrue(futures.isEmpty());

        // On peut tester avec une date passée pour voir si le mécanisme fonctionne
        // (Note: Si vous n'avez pas inséré de commandes en SQL, ce test sera vide)
        List<Commande> depuisLongtemps = commandeRepository.findByDateCommandeAfter(LocalDate.of(2020, 1, 1));
        assertNotNull(depuisLongtemps);
    }

    @Test // Test de la recherche par région (données issues de data.sql)
    public void testDispensaireByRegion() {
        // Dans data.sql, on a 'Nord', 'Sud', 'Est'
        String regionNom = "Nord";

        List<Dispensaire> result = dispensaireRepository.findByRegionNom(regionNom);

        assertFalse(result.isEmpty(), "Il devrait y avoir au moins un dispensaire dans le Nord");
        assertEquals("Dispensaire Central Paris", result.get(0).getNom());
    }

    @Test // Test de robustesse : région inexistante
    public void testDispensaireByRegionInconnue() {
        List<Dispensaire> result = dispensaireRepository.findByRegionNom("Région Imaginaire");
        assertTrue(result.isEmpty());
    }

}
