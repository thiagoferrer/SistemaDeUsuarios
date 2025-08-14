package br.com.empresa.sistema.service;

import br.com.empresa.sistema.model.Vendedor;

public class VendedorService {

    private Vendedor vendedor;

    public VendedorService(Vendedor vendedor) {
        this.vendedor = vendedor;
    }

    public void realizarVenda() {
        vendedor.setQuantidadeVendas(vendedor.getQuantidadeVendas() + 1);
        System.out.println("Venda realizada! Total: " + vendedor.getQuantidadeVendas());
    }

    public void consultarVendas() {
        System.out.println("Vendedor " + vendedor.getNome() + " tem " + vendedor.getQuantidadeVendas() + " vendas.");
    }
}
