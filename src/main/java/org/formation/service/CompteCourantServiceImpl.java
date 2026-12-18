package org.formation.service;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.formation.dto.CompteCourantDto;
import org.formation.entity.CompteCourant;
import org.formation.mapper.CompteCourantMapper;
import org.formation.repository.CompteCourantRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CompteCourantServiceImpl implements CompteCourantService {

    private final CompteCourantRepository repository;
    private final CompteCourantMapper mapper;

    @PostConstruct
    void initDb() {
        repository.saveAll(List.of(
                new CompteCourant(2500, LocalDate.of(2024, 1, 15)),
                new CompteCourant(300, LocalDate.of(2025, 6, 1)),
                new CompteCourant(10000, LocalDate.of(2023, 9, 30))
        ));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompteCourantDto> allComptes() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CompteCourantDto> getCompte(Long numeroCompte) {
        return repository.findById(numeroCompte).map(mapper::toDto);
    }

}
