package pharmacie.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @RequiredArgsConstructor @ToString
public class LigneCommande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Integer id;

    @Positive
    private int quantite;

    @ManyToOne(optional = false)
    @NonNull
    private Medicament medicament;

    @ManyToOne(optional = false)
    @NonNull
    private Commande commande;
}
