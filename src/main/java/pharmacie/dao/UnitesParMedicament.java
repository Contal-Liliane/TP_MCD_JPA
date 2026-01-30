package pharmacie.dao;

/**
 * Projection Spring Data JPA
 * Utilisée pour récupérer :
 * - le nom du médicament
 * - le nombre total d'unités commandées
 */
public interface UnitesParMedicament {

    String getNom();

    Long getUnites();
}
