package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.NumberConvert;
import com.example.service.ImcService;
import com.example.dto.ImcResponse;

@RestController
public class MathController {

    @Autowired
    private ImcService imcService;

    @GetMapping("/imc")
    public Double imc(@RequestParam String peso, @RequestParam String altura) {
        Double[] valores = convertParameters(peso, altura);
        return imcService.calcularImc(valores[0], valores[1]);
    }

    @GetMapping("/imc/classificacao")
    public ImcResponse imcClassificacao(@RequestParam String peso, @RequestParam String altura) {
        Double[] valores = convertParameters(peso, altura);
        Double imcCalculado = imcService.calcularImc(valores[0], valores[1]);
        String classificacao = imcService.getClassificacao(imcCalculado);

        return new ImcResponse(imcCalculado, classificacao);
    }

    private Double[] convertParameters(String peso, String altura) {
        try {
            Double pesoConvertido = NumberConvert.convertToDouble(peso);
            Double alturaConvertida = NumberConvert.convertToDouble(altura);
            return new Double[]{pesoConvertido, alturaConvertida};
        } catch (Exception e) {
            throw new RuntimeException("Erro na conversão dos parâmetros", e);
        }
    }
}
