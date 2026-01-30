package pharmacie.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.List;

@Entity
@Getter @Setter @NoArgsConstructor @RequiredArgsConstructor @ToString
public class Dispensaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Integer id;

    @NonNull
    @NotBlank
    private String nom;

    /**
     * Adresse postal du dispensaire
     */
    @OneToOne(optional = false, cascade = CascadeType.ALL)
    @JoinColumn(name = "adresse_id", nullable = false, unique = true)
    @NonNull
    private AdressePostale adresse;

    /**
     * Région du dispensaire
     */
    @ManyToOne(optional = false)
    @JoinColumn(name = "region_id", nullable = false)
    @NonNull
    private Region region;
    /**
     * Commandes passées par le dispensaire
     */
    @OneToMany(mappedBy = "dispensaire", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Commande> commandes;

}
