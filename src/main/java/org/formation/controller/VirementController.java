package org.formation.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.formation.dto.VirementCreateDto;
import org.formation.dto.VirementDto;
import org.formation.service.VirementService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("virements")
@RequiredArgsConstructor
public class VirementController {

    private final VirementService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    VirementDto effectuerVirement(@RequestBody @Valid VirementCreateDto dto) {
        return service.effectuerVirement(dto);
    }

}
