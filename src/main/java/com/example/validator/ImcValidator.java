package com.example.validator;

import com.example.exception.DivisionByZeroLikeException;
import com.example.exception.InvalidHeightException;
import com.example.exception.InvalidWeightException;

public class ImcValidator {

    public static void validate(Double peso, Double altura) {
        // Verifica se altura é zero (divisão por zero)
        if (altura == null || altura == 0) {
            throw new DivisionByZeroLikeException("altura não pode ser zero");
        }
        
        // Valida faixa da altura
        if (altura < 0.5 || altura > 2.5) {
            throw new InvalidHeightException("altura deve estar entre 0.5 e 2.5 metros");
        }
        
        // Valida faixa do peso
        if (peso == null || peso < 2 || peso > 400) {
            throw new InvalidWeightException("peso deve estar entre 2 e 400 kg");
        }
    }
}