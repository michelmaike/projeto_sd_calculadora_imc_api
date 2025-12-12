package com.example;

import com.example.exception.UnsupportedMathOperationException;

public class Operator {

    public Double calcularImc(Double peso, Double altura) {
        if (altura == null || altura <= 0) {
            throw new UnsupportedMathOperationException("altura não pode ser zero ou negativa");
        }
        if (peso == null || peso <= 0) {
            throw new UnsupportedMathOperationException("peso não pode ser zero ou negativo");
        }
        if (altura < 0.5 || altura > 2.5) {
            throw new UnsupportedMathOperationException("altura deve estar entre 0.5 e 2.5 metros");
        }
        if (peso < 2 || peso > 400) {
            throw new UnsupportedMathOperationException("peso deve estar entre 2 e 400 kg");
        }

        return peso / (altura * altura);
    }

    public String getClassificacao(Double imc) {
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
