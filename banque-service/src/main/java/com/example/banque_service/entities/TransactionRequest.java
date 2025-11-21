package com.example.banque_service.entities;

import lombok.Data;

@Data
public class TransactionRequest {
    private Long compteId;
    private double montant;
    private String date;          // optionnel, si tu veux l'utiliser plus tard
    private TypeTransaction type;
}
