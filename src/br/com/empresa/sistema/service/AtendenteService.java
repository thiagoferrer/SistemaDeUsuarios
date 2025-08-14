package br.com.empresa.sistema.service;

import br.com.empresa.sistema.model.Atendente;

public class AtendenteService {

    private Atendente atendente;

    public AtendenteService(Atendente atendente) {
        this.atendente = atendente;
    }

    public void receberPagamento(double valor) {
        atendente.setValorCaixa(atendente.getValorCaixa() + valor);
        System.out.println("Pagamento de R$ " + valor + " recebido. Total em caixa: R$ " + atendente.getValorCaixa());
    }

    public void fecharCaixa() {
        System.out.println("Caixa fechado. Valor final: R$ " + atendente.getValorCaixa());
        atendente.setValorCaixa(0.0);
    }
}
