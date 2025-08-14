package br.com.empresa.sistema.app;

import br.com.empresa.sistema.model.*;
import br.com.empresa.sistema.service.*;

public class Main {
    public static void main(String[] args) {

        Gerente gerente = new Gerente("Carlos", "carlos@empresa.com", "1234");
        GerenteService gerenteService = new GerenteService(gerente);

        Vendedor vendedor = new Vendedor("Ana", "ana@empresa.com", "5678");
        VendedorService vendedorService = new VendedorService(vendedor);

        Atendente atendente = new Atendente("João", "joao@empresa.com", "abcd");
        AtendenteService atendenteService = new AtendenteService(atendente);

        // Testando Gerente
        gerente.login();
        gerenteService.gerarRelatorioFinanceiro();
        gerenteService.consultarVendas();
        gerente.logoff();

        System.out.println("------------------------------------");

        // Testando Vendedor
        vendedor.login();
        vendedorService.realizarVenda();
        vendedorService.realizarVenda();
        vendedorService.consultarVendas();
        vendedor.logoff();

        System.out.println("------------------------------------");

        // Testando Atendente
        atendente.login();
        atendenteService.receberPagamento(200);
        atendenteService.receberPagamento(150);
        atendenteService.fecharCaixa();
        atendente.logoff();
    }
}
