package com.seuprojeto.service;

import com.seuprojeto.model.FaixaIMC;

import java.util.ArrayList;
import java.util.List;

public class IMCService {

    private List<FaixaIMC> tabela = new ArrayList<>();

    public IMCService() {
        inicializarTabela();
    }

    private void inicializarTabela() {
        tabela.add(new FaixaIMC("Abaixo do peso", 0, 18.5));
        tabela.add(new FaixaIMC("Peso normal", 18.5, 24.9));
        tabela.add(new FaixaIMC("Sobrepeso", 25, 29.9));
        tabela.add(new FaixaIMC("Obesidade I", 30, 34.9));
        tabela.add(new FaixaIMC("Obesidade II", 35, 39.9));
        tabela.add(new FaixaIMC("Obesidade III", 40, Double.MAX_VALUE));
    }

    public double calcularIMC(double peso, double altura) {
        return peso / Math.pow(altura, 2);
    }

    public String classificar(double imc) {
        return tabela.stream()
                .filter(f -> f.pertence(imc))
                .findFirst()
                .map(FaixaIMC::getDescricao)
                .orElse("Desconhecido");
    }

    public double pesoMinIdeal(double altura) {
        return 18.5 * Math.pow(altura, 2);
    }

    public double pesoMaxIdeal(double altura) {
        return 24.9 * Math.pow(altura, 2);
    }
}