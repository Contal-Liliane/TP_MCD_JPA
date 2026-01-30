package pharmacie.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import pharmacie.entity.Commande;

import java.time.LocalDate;
import java.util.List;

public interface CommandeRepository extends JpaRepository<Commande, Integer> {

    /**
     * Commandes saisies après une date donnée
     */
    List<Commande> findByDateCommandeAfter(LocalDate date);

    /**
     * Nombre total d’articles commandés par un dispensaire
     * (commandes déjà envoyées)
     */
    @Query("""
        SELECT SUM(l.quantite)
        FROM LigneCommande l
        JOIN l.commande c
        WHERE c.dispensaire.id = :idDispensaire
        AND c.dateEnvoi IS NOT NULL
    """)
    Long totalArticlesCommandes(Integer idDispensaire);

    /**
     * Commandes en cours pour un dispensaire
     */
    List<Commande> findByDispensaireIdAndDateEnvoiIsNull(Integer idDispensaire);
}
