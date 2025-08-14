package br.com.empresa.sistema.service;

import br.com.empresa.sistema.model.Gerente;

public class GerenteService {

    private Gerente gerente;

    public GerenteService(Gerente gerente) {
        this.gerente = gerente;
    }

    public void gerarRelatorioFinanceiro() {
        System.out.println("Gerente " + gerente.getNome() + " está gerando relatório financeiro...");
    }

    public void consultarVendas() {
        System.out.println("Gerente " + gerente.getNome() + " está consultando vendas...");
    }
}
