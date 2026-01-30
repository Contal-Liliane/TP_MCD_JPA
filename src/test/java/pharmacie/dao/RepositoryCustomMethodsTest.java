package pharmacie.dao;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;

import pharmacie.entity.*;

import java.time.LocalDate;
import java.util.List;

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
    private LigneCommandeRepository ligneCommandeRepository;

    @Autowired
    private DispensaireRepository dispensaireRepository;

    @Autowired
    private RegionRepository regionRepository;

    // =====================================================
    // MEDICAMENTS
    // =====================================================

    @Test
    void testMedicamentCustomMethods() {
        Medicament indisponible =
            medicamentRepository.findByNom("Lévofloxacine 500mg").orElseThrow();
        Medicament disponible =
            medicamentRepository.findByNom("Doliprane Effervescent 1g").orElseThrow();

        List<Medicament> disponibles = medicamentRepository.findByIndisponibleFalse();

        assertTrue(disponibles.contains(disponible));
        assertFalse(disponibles.contains(indisponible));
    }

    @Test
    void unMedicamentSansCategorieEstInterdit() {
        Categorie c = categorieRepository.findAll().get(0);
        Medicament m = new Medicament("Test", c);

        assertThrows(DataIntegrityViolationException.class, () ->
            medicamentRepository.saveAndFlush(m)
        );
    }

    // =====================================================
    // CATEGORIES
    // =====================================================

    @Test
    void testCategorieCustomMethods() {
        Categorie c1 = new Categorie("AnalgesiquesTest");
        Categorie c2 = new Categorie("AntibiotiquesTest");

        categorieRepository.saveAll(List.of(c1, c2));

        Categorie found = categorieRepository.findByLibelle("AnalgesiquesTest");
        assertNotNull(found);

        List<Categorie> list = categorieRepository.findByLibelleContaining("iquesTest");
        assertEquals(2, list.size());
    }

    @Test
    void supprimerCategorieSansMedicament() {
        Categorie c = new Categorie("Temporaire");
        categorieRepository.saveAndFlush(c);

        assertDoesNotThrow(() -> {
            categorieRepository.delete(c);
            categorieRepository.flush();
        });
    }

    @Test
    void supprimerCategorieAvecMedicamentsInterdit() {
        Categorie c = categorieRepository.findByLibelle("Antibiotiques");

        assertThrows(DataIntegrityViolationException.class, () -> {
            categorieRepository.delete(c);
            categorieRepository.flush();
        });
    }

    // =====================================================
    // COMMANDES
    // =====================================================

    @Test
    void testCommandeAfterDate() {
        List<Commande> futures =
            commandeRepository.findByDateCommandeAfter(LocalDate.now().plusDays(1));
        assertTrue(futures.isEmpty());
    }

    @Test
    void supprimerCommandeSupprimeLignes() {
        // 1. Récupérer des entités de base
        Dispensaire d = dispensaireRepository.findAll().get(0);
        Medicament m = medicamentRepository.findAll().get(0);

        // 2. Créer la commande
        Commande c = new Commande();
        c.setDispensaire(d);

        // IMPORTANT : On réassigne 'c' avec le résultat du save
        // Cela garantit que 'c' est l'instance "persistante" gérée par Hibernate
        c = commandeRepository.saveAndFlush(c);

        // 3. Créer la ligne de commande en utilisant l'instance persistée 'c'
        LigneCommande lc = new LigneCommande(m, c);
        lc.setQuantite(2);

        // On sauvegarde la ligne
        ligneCommandeRepository.saveAndFlush(lc);

        // Vérification intermédiaire
        long countAvant = ligneCommandeRepository.count();
        assertTrue(countAvant > 0, "La ligne de commande devrait être enregistrée");

        // 4. Suppression de la commande
        // Comme Commande a CascadeType.ALL sur ses lignes, cela supprimera lc
        commandeRepository.delete(c);

        // On force la synchronisation pour déclencher la suppression en base
        commandeRepository.flush();

        // 5. Vérification finale
        assertEquals(countAvant - 1, ligneCommandeRepository.count(), "La ligne de commande aurait dû être supprimée par cascade");
    }

    // =====================================================
    // DISPENSAIRES
    // =====================================================

    @Test
    void testDispensaireByRegion() {
        List<Dispensaire> result =
            dispensaireRepository.findByRegionNom("Nord");

        assertFalse(result.isEmpty());
    }

    @Test
    void supprimerDispensaireSupprimeCommandes() {
        Dispensaire d = dispensaireRepository.findAll().get(0);

        Commande c = new Commande();
        c.setDispensaire(d);
        commandeRepository.saveAndFlush(c);

        assertEquals(1, commandeRepository.count());

        dispensaireRepository.delete(d);
        dispensaireRepository.flush();

        assertEquals(0, commandeRepository.count());
    }
}
