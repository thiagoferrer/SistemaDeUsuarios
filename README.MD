# Sistema de Usuários - Herança e Polimorfismo em Java

Este projeto é um exemplo prático de **Herança** e **Polimorfismo** em Java, com separação de responsabilidades utilizando pacotes `model` e `service`.  
Foi desenvolvido no IntelliJ IDEA e simula operações para três tipos de usuários: **Gerente**, **Vendedor** e **Atendente**.

## 📂 Estrutura do Projeto
```

src/
└── br/com/empresa/sistema/
├── app/
│   └── Main.java
│
├── model/
│   ├── Usuario.java
│   ├── Gerente.java
│   ├── Vendedor.java
│   └── Atendente.java
│
└── service/
├── GerenteService.java
├── VendedorService.java
└── AtendenteService.java

````

## 🧩 Regras de Negócio

### Classe `Usuario` (abstrata)
- Atributos: `nome`, `email`, `senha`, `isAdmin`.
- Métodos comuns: `login`, `logoff`, `alterarDados`, `alterarSenha`.

### Classe `Gerente`
- `isAdmin` sempre **true**.
- Métodos no `GerenteService`:  
  - `gerarRelatorioFinanceiro()`  
  - `consultarVendas()`

### Classe `Vendedor`
- Atributos: `quantidadeVendas`, `isAdmin` sempre **false**.
- Métodos no `VendedorService`:  
  - `realizarVenda()` (incrementa vendas)  
  - `consultarVendas()`

### Classe `Atendente`
- Atributos: `valorCaixa`, `isAdmin` sempre **false**.
- Métodos no `AtendenteService`:  
  - `receberPagamento(valor)` (incrementa o caixa)  
  - `fecharCaixa()` (zera o caixa e exibe valor final)

---

## 🖥️ Exemplo de Saída

```
Carlos logou no sistema.
Gerente Carlos está gerando relatório financeiro...
Gerente Carlos está consultando vendas...
Carlos saiu do sistema.
------------------------------------
Ana logou no sistema.
Venda realizada! Total: 1
Venda realizada! Total: 2
Vendedor Ana tem 2 vendas.
Ana saiu do sistema.
------------------------------------
João logou no sistema.
Pagamento de R$ 200.0 recebido. Total em caixa: R$ 200.0
Pagamento de R$ 150.0 recebido. Total em caixa: R$ 350.0
Caixa fechado. Valor final: R$ 350.0
João saiu do sistema.
```

## 📚 Conceitos Demonstrados

* **Herança**: `Gerente`, `Vendedor` e `Atendente` estendem `Usuario`.
* **Polimorfismo**: Uso de métodos genéricos sobrescritos em diferentes classes.
* **Encapsulamento**: Atributos privados com getters e setters.
* **Separação de responsabilidades**: Classes `Service` manipulam regras de negócio.

---

📝 Autor: Thiago Ferrer


