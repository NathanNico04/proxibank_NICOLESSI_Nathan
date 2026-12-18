package org.formation.service;

import org.formation.dto.CompteCourantDto;

import java.util.List;
import java.util.Optional;

public interface CompteCourantService {

    List<CompteCourantDto> allComptes();
    Optional<CompteCourantDto> getCompte(Long numeroCompte);

}
