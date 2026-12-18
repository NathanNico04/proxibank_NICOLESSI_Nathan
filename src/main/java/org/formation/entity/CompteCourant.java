package org.formation.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class CompteCourant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long numeroCompte;
    private double solde;
    private LocalDate dateOuverture;
    private double autorisationDecouvert = 1000;

    public CompteCourant(double solde, LocalDate dateOuverture) {
        this.solde = solde;
        this.dateOuverture = dateOuverture;
    }

}
