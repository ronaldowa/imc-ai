package com.seuprojeto;

import com.seuprojeto.controller.IMCController;
import com.seuprojeto.model.Pessoa;
import com.seuprojeto.service.IMCService;
import com.seuprojeto.service.IAService;
import com.seuprojeto.view.ConsoleView;

public class Main {

    public static void main(String[] args) {

        ConsoleView view = new ConsoleView();

        double peso = view.lerPeso();
        double altura = view.lerAltura();

        Pessoa pessoa = new Pessoa(peso, altura);

        IMCService imcService = new IMCService();

        String apiKey = System.getenv("OPENAI_API_KEY");
        IAService iaService = new IAService(apiKey);

        IMCController controller =
                new IMCController(imcService, iaService, view);

        controller.processar(pessoa);
    }
}