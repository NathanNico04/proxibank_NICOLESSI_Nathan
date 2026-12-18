package org.formation.service;

import org.formation.dto.VirementCreateDto;
import org.formation.dto.VirementDto;

public interface VirementService {

    VirementDto effectuerVirement(VirementCreateDto dto);

}
