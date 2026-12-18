package org.formation.service;

import lombok.RequiredArgsConstructor;
import org.formation.dto.VirementCreateDto;
import org.formation.dto.VirementDto;
import org.formation.entity.CompteCourant;
import org.formation.mapper.CompteCourantMapper;
import org.formation.repository.CompteCourantRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class VirementServiceImpl implements VirementService {

    private final CompteCourantRepository repository;
    private final CompteCourantMapper mapper;

    @Override
    @Transactional
    public VirementDto effectuerVirement(VirementCreateDto dto) {
        if (dto.compteDebit().equals(dto.compteCredit())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le compte à débiter et le compte à créditer doivent être différents");
        }

        CompteCourant debit = repository.findById(dto.compteDebit())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Le compte " + dto.compteDebit() + " est introuvable"));
        CompteCourant credit = repository.findById(dto.compteCredit())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Le compte " + dto.compteCredit() + " est introuvable"));

        if (debit.getSolde() - dto.montant() < -debit.getAutorisationDecouvert()) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT, "Solde insuffisant sur le compte " + debit.getNumeroCompte()
                    + " : le virement dépasse l'autorisation de découvert de " + debit.getAutorisationDecouvert() + " euros");
        }

        debit.setSolde(debit.getSolde() - dto.montant());
        credit.setSolde(credit.getSolde() + dto.montant());

        return new VirementDto(dto.montant(), LocalDateTime.now(), mapper.toDto(debit), mapper.toDto(credit));
    }

}
