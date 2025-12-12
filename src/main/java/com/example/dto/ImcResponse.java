package com.example.dto;

public class ImcResponse {

    private final Double imc;
    private final String classificacao;

    public ImcResponse(Double imc, String classificacao) {
        this.imc = imc;
        this.classificacao = classificacao;
    }

    public Double getImc() {
        return imc;
    }

    public String getClassificacao() {
        return classificacao;
    }
}
