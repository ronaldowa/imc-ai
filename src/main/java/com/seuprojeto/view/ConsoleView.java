package com.seuprojeto.view;

import com.seuprojeto.model.FaixaIMC;

import java.util.List;
import java.util.Scanner;

public class ConsoleView {

    private Scanner scanner = new Scanner(System.in);

    public double lerPeso() {
        System.out.print("Informe o peso: ");
        return Double.parseDouble(scanner.nextLine());
    }

    public double lerAltura() {
        System.out.print("Informe a altura: ");
        return Double.parseDouble(scanner.nextLine());
    }

    // 🔥 RESULTADO PRINCIPAL
    public void exibirResultado(double imc, String classificacao) {

        System.out.printf("IMC: %.2f%n", imc);
        System.out.println("Classificação: " + classificacao);

        if (classificacao.equals("Abaixo do peso")) {
            System.out.println("Recomendação: ganho de peso.");
        } else if (classificacao.contains("Obesidade") || classificacao.contains("Sobrepeso")) {
            System.out.println("Recomendação: redução de peso.");
        } else {
            System.out.println("Recomendação: manter peso.");
        }
    }

    // 🔥 FAIXAS
    public void exibirTodasFaixas(double altura, List<FaixaIMC> tabela) {

        System.out.println("\n=== FAIXAS DE PESO PARA SUA ALTURA ===");

        for (FaixaIMC faixa : tabela) {
            exibirFaixaPeso(faixa, altura);
        }
    }

    private void exibirFaixaPeso(FaixaIMC faixa, double altura) {

        double pesoMin = faixa.getMin() * Math.pow(altura, 2);
        double pesoMax = faixa.getMax() == Double.MAX_VALUE
                ? Double.MAX_VALUE
                : faixa.getMax() * Math.pow(altura, 2);

        if (faixa.getMin() == 0) {
            System.out.printf("%s: até %.2f kg%n", faixa.getDescricao(), pesoMax);

        } else if (faixa.getMax() == Double.MAX_VALUE) {
            System.out.printf("%s: acima de %.2f kg%n", faixa.getDescricao(), pesoMin);

        } else {
            System.out.printf("%s: %.2f kg até %.2f kg%n",
                    faixa.getDescricao(), pesoMin, pesoMax);
        }
    }

    // 🔥 AJUSTE DE PESO
    public void exibirAjustePeso(double pesoAtual, double altura, double imc) {

        double pesoMinIdeal = 18.5 * Math.pow(altura, 2);
        double pesoMaxIdeal = 24.9 * Math.pow(altura, 2);

        if (imc < 18.5) {
            double ganho = pesoMinIdeal - pesoAtual;
            System.out.printf("Ajuste necessário: ganhar %.2f kg%n", ganho);

        } else if (imc > 24.9) {
            double perda = pesoAtual - pesoMaxIdeal;
            System.out.printf("Ajuste necessário: perder %.2f kg%n", perda);

        } else {
            System.out.println("Ajuste necessário: nenhum.");
        }
    }

    // 🔥 TEMPO
    public void exibirTempoMeta(double pesoAtual, double altura, double imc) {

        double pesoMinIdeal = 18.5 * Math.pow(altura, 2);
        double pesoMaxIdeal = 24.9 * Math.pow(altura, 2);

        if (imc < 18.5) {
            double ajuste = pesoMinIdeal - pesoAtual;
            int semanas = (int) Math.ceil(ajuste / 0.5);
            System.out.printf("Tempo estimado: %d semanas (ganho)%n", semanas);

        } else if (imc > 24.9) {
            double ajuste = pesoAtual - pesoMaxIdeal;
            int semanas = (int) Math.ceil(ajuste / 0.5);
            System.out.printf("Tempo estimado: %d semanas (perda)%n", semanas);

        } else {
            System.out.println("Tempo estimado: já está ideal.");
        }
    }

    // 🔥 IA OUTPUT
    public void exibirRelatorioIA(String relatorio) {
        System.out.println("\n=== RELATÓRIO IA ===");
        System.out.println(relatorio);
    }
}