package com.example.service;

import org.springframework.stereotype.Service;
import com.example.validator.ImcValidator;

@Service
public class ImcService {

    public Double calcularImc(Double peso, Double altura) {
        ImcValidator.validate(peso, altura);
        
        // Fórmula: IMC = peso / (altura²)
        return peso / (altura * altura);
    }

    public String getClassificacao(Double imc) {
        if (imc == null) {
            throw new IllegalArgumentException("imc não pode ser nulo");
        }
        
        // Classificação baseada na OMS
        if (imc < 18.5) {
            return "abaixo do peso";
        } else if (imc < 25) {
            return "peso normal";
        } else if (imc < 30) {
            return "sobrepeso";
        } else if (imc < 35) {
            return "obesidade grau I";
        } else if (imc < 40) {
            return "obesidade grau II";
        } else {
            return "obesidade grau III";
        }
    }
}