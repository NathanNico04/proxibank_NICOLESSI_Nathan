package org.formation.dto;

import java.time.LocalDateTime;

public record VirementDto(double montant, LocalDateTime dateVirement, CompteCourantDto compteDebit, CompteCourantDto compteCredit) {}
