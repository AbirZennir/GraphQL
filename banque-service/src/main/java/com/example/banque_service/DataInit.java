package com.example.banque_service;

import com.example.banque_service.entities.Compte;
import com.example.banque_service.entities.TypeCompte;
import com.example.banque_service.repositories.CompteRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInit {

    private final CompteRepository compteRepository;

        @PostConstruct
        public void initData() {
            compteRepository.save(new Compte(TypeCompte.COURANT, 12000));
            compteRepository.save(new Compte(TypeCompte.EPARGNE, 50000));

        }

    }

