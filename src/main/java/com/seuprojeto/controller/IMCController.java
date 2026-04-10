package com.seuprojeto.controller;

import com.seuprojeto.model.Pessoa;
import com.seuprojeto.service.IMCService;
import com.seuprojeto.service.IAService;
import com.seuprojeto.view.ConsoleView;

public class IMCController {

    private IMCService imcService;
    private IAService iaService;
    private ConsoleView view;

    public IMCController(IMCService imcService, IAService iaService, ConsoleView view) {
        this.imcService = imcService;
        this.iaService = iaService;
        this.view = view;
    }

    public void processar(Pessoa pessoa) {

        double imc = imcService.calcularIMC(
                pessoa.getPeso(),
                pessoa.getAltura()
        );

        String classificacao = imcService.classificar(imc);

        // 🔥 VIEW
        view.exibirResultado(imc, classificacao);

        view.exibirAjustePeso(
                pessoa.getPeso(),
                pessoa.getAltura(),
                imc
        );

        view.exibirTempoMeta(
                pessoa.getPeso(),
                pessoa.getAltura(),
                imc
        );

        String relatorio = iaService.gerarRelatorio(
                pessoa.getPeso(),
                pessoa.getAltura(),
                imc,
                classificacao
        );

        view.exibirRelatorioIA(relatorio);
    }
}