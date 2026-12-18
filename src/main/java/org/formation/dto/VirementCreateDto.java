package org.formation.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record VirementCreateDto(
        @NotNull(message = "Le compte à débiter est obligatoire")
        Long compteDebit,
        @NotNull(message = "Le compte à créditer est obligatoire")
        Long compteCredit,
        @Positive(message = "Le montant doit être strictement positif")
        double montant) { }
