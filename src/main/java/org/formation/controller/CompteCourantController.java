package org.formation.controller;

import lombok.RequiredArgsConstructor;
import org.formation.dto.CompteCourantDto;
import org.formation.service.CompteCourantService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("comptes")
@RequiredArgsConstructor
public class CompteCourantController {

    private final CompteCourantService service;

    @GetMapping
    List<CompteCourantDto> comptes() {
        return service.allComptes();
    }

    @GetMapping("{numeroCompte}")
    ResponseEntity<CompteCourantDto> compte(@PathVariable Long numeroCompte) {
        return service.getCompte(numeroCompte)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

}
