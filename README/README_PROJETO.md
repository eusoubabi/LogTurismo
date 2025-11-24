# LogTurismo - Sistema de Logística e Turismo

## 📋 Visão Geral

LogTurismo é um **sistema ERP completo** desenvolvido em Java para gerenciar operações de uma empresa que atua em dois segmentos:
- **Logística**: Gestão de fretes, frotas e operações de entrega
- **Turismo**: Gestão de pacotes turísticos, reservas e vendas

O sistema possui **15 telas funcionais** distribuídas em 3 módulos principais:

## 🎯 Módulos e Funcionalidades

### 1️⃣ Módulo Cliente (3 Telas)
- **Tela 1**: Orçamento Rápido de Frete
- **Tela 2**: Vitrine de Pacotes Turísticos
- **Tela 3**: Acompanhamento de Pedidos/Reservas (Minhas Compras)

### 2️⃣ Módulo Logística (6 Telas)
- **Tela 4**: Cadastro de Veículos e Frotas
- **Tela 5**: Controle de Estoque e Insumos
- **Tela 6**: Gestão de Ordens de Serviço
- **Tela 7**: Roteirização e Alocação de Viagens
- **Tela 8**: Gestão de Manutenções e Custos Operacionais
- **Tela 9**: Relatórios de Desempenho Operacional (OTIF)

### 3️⃣ Módulo Turismo (6 Telas)
- **Tela 10**: Cadastro de Clientes
- **Tela 11**: Cadastro e Montagem de Pacotes Turísticos
- **Tela 12**: Cadastro e Gestão de Parceiros/Fornecedores
- **Tela 13**: Gestão de Reservas e Vendas (Booking)
- **Tela 14**: Gestão de Contas a Pagar
- **Tela 15**: Relatórios de Vendas e Rentabilidade

## 🏗️ Arquitetura do Projeto

```
LogTurismo/
├── src/
│   └── com/logturismo/
│       ├── Main.java                          # Ponto de entrada
│       ├── model/                             # Classes de modelo
│       │   ├── Usuario.java
│       │   ├── OrcamentoFrete.java
│       │   ├── PacoteTuristico.java
│       │   ├── Veiculo.java
│       │   ├── Insumo.java
│       │   ├── OrdemServico.java
│       │   ├── Reserva.java
│       │   ├── Parceiro.java
│       │   ├── ContaPagar.java
│       │   └── Manutencao.java
│       ├── view/                              # Classes de interface
│       │   ├── TelaLogin.java
│       │   ├── TelaPrincipal.java
│       │   ├── Tela1OrcamentoFrete.java
│       │   ├── Tela2VitrinePacotes.java
│       │   ├── Tela3AcompanhamentoPedidos.java
│       │   ├── Tela4CadastroVeiculos.java
│       │   ├── Tela5EstoqueInsumos.java
│       │   ├── Tela6OrdensServico.java
│       │   ├── Tela7Roteirizacao.java
│       │   ├── Tela8Manutencoes.java
│       │   ├── Tela9RelatoriosOperacional.java
│       │   ├── Tela10CadastroClientes.java
│       │   ├── Tela11MontagemPacotes.java
│       │   ├── Tela12GestParceiros.java
│       │   ├── Tela13Booking.java
│       │   ├── Tela14ContasPagar.java
│       │   └── Tela15RelatoriosVendas.java
│       ├── controller/                        # Lógica de aplicação
│       │   └── ApplicationController.java
│       ├── database/                          # Gerenciamento de dados
│       │   └── DatabaseManager.java
│       └── util/                              # Classes utilitárias
├── bin/                                       # Arquivos compilados
├── build.bat                                  # Script de build (Windows)
├── build.sh                                   # Script de build (Linux/Mac)
└── README.md                                  # Este arquivo

```

## 🚀 Como Executar

### Pré-requisitos
- **Java 21** ou superior instalado
- **Windows**, **Linux** ou **macOS**

### Execução no Windows

1. Abra o Prompt de Comando (cmd)
2. Navegue até a pasta do projeto:
   ```bash
   cd C:\Projetos\LogTurismo
   ```
3. Execute o script de build:
   ```bash
   build.bat
   ```

### Execução no Linux/macOS

1. Abra um Terminal
2. Navegue até a pasta do projeto:
   ```bash
   cd ~/Projetos/LogTurismo
   ```
3. Dê permissão de execução ao script:
   ```bash
   chmod +x build.sh
   ```
4. Execute o script:
   ```bash
   ./build.sh
   ```

### Execução Manual

Se preferir compilar e executar manualmente:

```bash
# Compilar
javac -d bin -sourcepath src src/com/logturismo/*.java src/com/logturismo/model/*.java src/com/logturismo/view/*.java src/com/logturismo/controller/*.java src/com/logturismo/database/*.java

# Executar
java -cp bin com.logturismo.Main
```

## 👤 Credenciais de Teste

Use as seguintes credenciais para acessar o sistema:

| Usuário | Email | Senha | Tipo |
|---------|-------|-------|------|
| Admin | admin@logturismo.com | 123456 | ADMIN |
| João Silva | joao@email.com | 123456 | CLIENTE |
| Carlos Motorista | carlos@logturismo.com | 123456 | MOTORISTA |

## 📊 Métricas Principais

### OTIF (On-Time In-Full)
- **Definição**: Percentual de pedidos entregues no prazo e completos
- **Fórmula**: (Pedidos Perfeitos / Total de Pedidos) × 100
- **Importância**: Mede a satisfação do cliente na logística

### Margem de Lucro por Pacote
- **Definição**: Percentual de receita que se transforma em lucro
- **Fórmula**: ((Preço Venda - Custo) / Preço Venda) × 100
- **Importância**: Indica rentabilidade de cada pacote turístico

### Custo por KM
- **Definição**: Custo operacional médio por quilômetro rodado
- **Cálculo**: Custos Totais / Quilometragem Total

## 🎨 Interface

O sistema utiliza **Swing (Java AWT)** para criar uma interface gráfica profissional com:
- Design responsivo e intuitivo
- Tabelas para visualização de dados
- Formulários para entrada de dados
- Cores temáticas por módulo:
  - 🟢 **Verde**: Módulo Cliente
  - 🔵 **Azul**: Módulo Logística
  - 🟣 **Roxo**: Módulo Turismo

## 💾 Dados

O sistema utiliza um gerenciador de dados em memória (**DatabaseManager**) que:
- Armazena dados em listas (ArrayLists)
- Fornece operações CRUD completas
- Calcula métricas em tempo real
- Inicializa dados de demonstração

Para usar banco de dados persistente, integre com:
- MySQL
- PostgreSQL
- SQLite

## 📝 Funcionalidades Principais

### Logística
✅ Cadastro e gestão de veículos  
✅ Controle de estoque com alertas de ponto mínimo  
✅ Ordens de serviço com atribuição de motorista/veículo  
✅ Roteirização otimizada de entregas  
✅ Registro e gestão de manutenções  
✅ Relatórios com métrica OTIF  

### Turismo
✅ Vitrine de pacotes com filtros  
✅ Cadastro de clientes  
✅ Montagem de pacotes com cálculo automático de margem  
✅ Gestão de parceiros (hotéis, aéreas, etc)  
✅ Sistema de booking com geração de voucher  
✅ Controle de contas a pagar a parceiros  
✅ Relatórios de vendas e rentabilidade  

## 🔧 Desenvolvimento Futuro

- Integração com banco de dados
- API REST para acesso remoto
- Sistema de relatórios em PDF
- Integração com GPS para roteirização real
- Autenticação com 2FA
- Dashboard com gráficos em tempo real
- Suporte a múltiplos usuários simultâneos
- Backup automático de dados

## 📄 Licença

Este projeto é de código aberto e pode ser utilizado livremente.

## 👨‍💻 Desenvolvedor

Desenvolvido como um sistema completo de ERP para Logística e Turismo.

---

**Versão**: 1.0.0  
**Data**: Novembro 2025  
**Linguagem**: Java 21  
**Framework**: Swing (AWT)
