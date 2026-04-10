package com.seuprojeto.model;

public class FaixaIMC {

    private String descricao;
    private double min;
    private double max;

    public FaixaIMC(String descricao, double min, double max) {
        this.descricao = descricao;
        this.min = min;
        this.max = max;
    }

    public boolean pertence(double imc) {
        return imc >= min && imc <= max;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getMin() {
        return min;
    }

    public double getMax() {
        return max;
    }
}