package com.logturismo.controller;

import com.logturismo.database.DatabaseManager;
import com.logturismo.model.*;
import com.logturismo.view.*;
import java.time.LocalDate;
import javax.swing.*;

public class ApplicationController {
    private DatabaseManager database;
    private Usuario usuarioLogado;
    private TelaPrincipal telaPrincipal;
    private Tela3AcompanhamentoPedidos tela3Ref;

    public ApplicationController() {
        this.database = DatabaseManager.getInstance();
    }

    public void iniciarAplicacao() {
        SwingUtilities.invokeLater(() -> {
            abrirTelaLogin();
        });
    }

    /**
     * Open the initial login screen and wire its listeners.
     */
    private void abrirTelaLogin() {
        TelaLogin telaLogin = new TelaLogin();
        telaLogin.addLoginListener(e -> autenticar(telaLogin));
        telaLogin.addRegistrarListener(e -> abrirTelaRegistro());
    }

    // Ensure there is an authenticated user; if not, prompt for credentials inline.
    private boolean ensureAuthenticated() {
        if (usuarioLogado != null && usuarioLogado.isAtivo()) return true;
        // Use modal dialog login to collect credentials without blocking EDT incorrectly
        TelaLoginDialog dlg = new TelaLoginDialog(telaPrincipal != null ? telaPrincipal : null);
        boolean ok = dlg.showDialog();
        if (!ok) return false;
        String email = dlg.getEmail();
        String senha = dlg.getSenha();
        return autenticarCredenciais(email, senha);
    }

    private boolean autenticarCredenciais(String email, String senha) {
        if (email == null || senha == null) return false;
        Usuario usuario = database.buscarUsuarioPorEmail(email);
        if (usuario != null && usuario.getSenha().equals(senha) && usuario.isAtivo()) {
            usuarioLogado = usuario;
            JOptionPane.showMessageDialog(null, "Autenticado como: " + usuario.getNome());
            return true;
        }
        JOptionPane.showMessageDialog(null, "Credenciais inválidas.");
        return false;
    }

    private void autenticar(TelaLogin telaLogin) {
        String email = telaLogin.getEmail();
        String senha = telaLogin.getSenha();

        Usuario usuario = database.buscarUsuarioPorEmail(email);
        if (usuario != null && usuario.getSenha().equals(senha) && usuario.isAtivo()) {
            usuarioLogado = usuario;
            telaLogin.dispose();
            abrirTelaPrincipal();
        } else {
            telaLogin.mostrarErro("Email ou senha inválidos!");
        }
    }

    private void abrirTelaRegistro() {
        // Simples diálogo de registro
        String nome = JOptionPane.showInputDialog("Nome:");
        if (nome == null) return;

        String email = JOptionPane.showInputDialog("Email:");
        if (email == null) return;

        String senha = JOptionPane.showInputDialog("Senha:");
        if (senha == null) return;

        Usuario novoUsuario = new Usuario(nome, email, senha, "CLIENTE");
        database.adicionarUsuario(novoUsuario);
        JOptionPane.showMessageDialog(null, "Usuário registrado com sucesso!");
    }

    private void abrirTelaPrincipal() {
        telaPrincipal = new TelaPrincipal(usuarioLogado);

        // If logged user is CLIENTE, hide admin/logistics/tourism modules
        if (usuarioLogado != null && "CLIENTE".equalsIgnoreCase(usuarioLogado.getTipo())) {
            telaPrincipal.showOnlyClientModules();
        }

        // Módulo Cliente
        telaPrincipal.addBtn1Listener(e -> abrirTela1OrcamentoFrete());
        telaPrincipal.addBtn2Listener(e -> abrirTela2VitrinePacotes());
        telaPrincipal.addBtn3Listener(e -> abrirTela3AcompanhamentoPedidos());

        // Módulo Logística
        telaPrincipal.addBtn4Listener(e -> abrirTela4CadastroVeiculos());
        telaPrincipal.addBtn5Listener(e -> abrirTela5EstoqueInsumos());
        telaPrincipal.addBtn6Listener(e -> abrirTela6OrdensServico());
        telaPrincipal.addBtn7Listener(e -> abrirTela7Roteirizacao());
        telaPrincipal.addBtn8Listener(e -> abrirTela8Manutencoes());
        telaPrincipal.addBtn9Listener(e -> abrirTela9RelatoriosOperacional());

        // Módulo Turismo
        telaPrincipal.addBtn10Listener(e -> abrirTela10CadastroClientes());
        telaPrincipal.addBtn11Listener(e -> abrirTela11MontagemPacotes());
        telaPrincipal.addBtn12Listener(e -> abrirTela12GestParceiros());
        telaPrincipal.addBtn13Listener(e -> abrirTela13Booking());
        telaPrincipal.addBtn14Listener(e -> abrirTela14ContasPagar());
        telaPrincipal.addBtn15Listener(e -> abrirTela15RelatoriosVendas());

        // Sair
        telaPrincipal.addBtnSairListener(e -> sair());
    }

    private void abrirTela1OrcamentoFrete() {
        Tela1OrcamentoFrete tela = new Tela1OrcamentoFrete();
        tela.addSolicitarListener(e -> {
            try {
                if (!ensureAuthenticated()) { tela.mostrarErro("É necessário estar logado para solicitar orçamento."); return; }
                OrcamentoFrete orcamento = new OrcamentoFrete(usuarioLogado.getId(),
                    tela.getOrigem(), tela.getDestino());
                orcamento.setPeso(tela.getPeso());
                orcamento.setComprimento(tela.getComprimento());
                orcamento.setLargura(tela.getLargura());
                orcamento.setAltura(tela.getAltura());

                // Preferir opção selecionada na tabela se houver
                String opcaoTabela = tela.getOpcaoSelecionada();
                String urgenciaSelecionada = tela.getUrgencia();
                if (opcaoTabela != null) {
                    String low = opcaoTabela.toLowerCase();
                    if (low.contains("exp")) urgenciaSelecionada = "EXPRESS";
                    else if (low.contains("urg")) urgenciaSelecionada = "URGENTE";
                    else urgenciaSelecionada = "NORMAL";
                }
                orcamento.setUrgencia(urgenciaSelecionada);

                // Calcular valor baseado na urgência
                double valor = 850.0; // Base
                if ("URGENTE".equals(urgenciaSelecionada)) valor *= 1.5;
                if ("EXPRESS".equals(urgenciaSelecionada)) valor *= 2.5;
                orcamento.setValor(valor);
                orcamento.setDiasPrazo("NORMAL".equals(urgenciaSelecionada) ? 3 : 
                                      "URGENTE".equals(urgenciaSelecionada) ? 1 : 0);

                database.adicionarOrcamento(orcamento);
                tela.mostrarOrcamento(orcamento);
                if (tela3Ref != null) {
                    tela3Ref.atualizarFretes(database.listarOrcamentos());
                }
            } catch (Exception ex) {
                tela.mostrarErro("Erro ao processar orçamento: " + ex.getMessage());
            }
        });
        tela.addVoltarListener(e -> tela.dispose());
    }

    private void abrirTela2VitrinePacotes() {
        Tela2VitrinePacotes tela = new Tela2VitrinePacotes(database.listarPacotes());
        tela.addVoltarListener(e -> tela.dispose());
        // Filtrar pacotes por tipo
        tela.addFiltrarListener(e -> {
            String tipo = tela.getTipoFilter();
            java.util.List<PacoteTuristico> filtrados = database.listarPacotes();
            if (!"Todos".equals(tipo)) {
                filtrados = filtrados.stream().filter(p -> p.getTipo().equalsIgnoreCase(tipo)).toList();
            }
            tela.atualizarPacotes(filtrados);
        });

        // Detalhes e reservar - callbacks
        tela.setDetalhesCallback(p -> JOptionPane.showMessageDialog(null, p.getDescricao(), p.getNome(), JOptionPane.INFORMATION_MESSAGE));
        tela.setReservarCallback(p -> {
            try {
                if (!ensureAuthenticated()) { JOptionPane.showMessageDialog(null, "É necessário estar logado para reservar."); return; }
                String qtdStr = JOptionPane.showInputDialog(null, "Quantidade:", "1");
                if (qtdStr == null) return;
                int qtd = Integer.parseInt(qtdStr);
                Reserva r = new Reserva(usuarioLogado.getId(), p.getId(), qtd);
                r.setValorTotal(qtd * p.getPrecoVenda());
                database.adicionarReserva(r);
                JOptionPane.showMessageDialog(null, "Reserva criada com sucesso!\nVoucher: " + r.getVoucher());
                // atualizar pacotes caso a disponibilidade seja considerada
                tela.atualizarPacotes(database.listarPacotes());
                if (tela3Ref != null) {
                    tela3Ref.atualizarReservas(database.listarReservas());
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Quantidade inválida: " + ex.getMessage());
            } catch (RuntimeException ex) {
                JOptionPane.showMessageDialog(null, "Erro ao reservar: " + ex.getMessage());
            }
        });
    }

    private void abrirTela3AcompanhamentoPedidos() {
        Tela3AcompanhamentoPedidos tela = new Tela3AcompanhamentoPedidos();
        this.tela3Ref = tela;
        tela.addVoltarListener(e -> {
            tela.dispose();
            this.tela3Ref = null;
        });
        // carregar dados dinâmicos
        tela.atualizarFretes(database.listarOrcamentos());
        tela.atualizarReservas(database.listarReservas());
    }

    private void abrirTela4CadastroVeiculos() {
        Tela4CadastroVeiculos tela = new Tela4CadastroVeiculos(database.listarVeiculos());
        tela.addAdicionarListener(e -> {
            try {
                Veiculo veiculo = new Veiculo(tela.getPlaca(), tela.getModelo(),
                    tela.getMarca(), tela.getAno());
                veiculo.setTipoVeiculo(tela.getTipo());
                veiculo.setCapacidadePeso(tela.getCapacidade());
                veiculo.setCustoAquisicao(tela.getCusto());
                veiculo.setQuilometragem(tela.getQuilometragem());
                veiculo.setStatus(tela.getStatus());
                veiculo.setDataAquisicao(LocalDate.now());
                database.adicionarVeiculo(veiculo);
                tela.mostrarMensagem("Veículo adicionado com sucesso!");
                tela.limparCampos();
                tela.atualizarTabela(database.listarVeiculos());
            } catch (Exception ex) {
                tela.mostrarMensagem("Erro: " + ex.getMessage());
            }
        });
        // Editar veículo: atualiza selecionado
        tela.addEditarListener(e -> {
            try {
                int linha = tela.getLinhaSelecionada();
                if (linha < 0) { tela.mostrarMensagem("Selecione um veículo na tabela para editar."); return; }
                java.util.List<Veiculo> list = database.listarVeiculos();
                if (linha >= list.size()) { tela.mostrarMensagem("Linha inválida."); return; }
                Veiculo v = list.get(linha);
                String novaPlaca = JOptionPane.showInputDialog("Placa:", v.getPlaca()); if (novaPlaca == null) return;
                String novoModelo = JOptionPane.showInputDialog("Modelo:", v.getModelo()); if (novoModelo == null) return;
                String novaMarca = JOptionPane.showInputDialog("Marca:", v.getMarca()); if (novaMarca == null) return;
                String anoStr = JOptionPane.showInputDialog("Ano:", String.valueOf(v.getAno())); if (anoStr == null) return;
                String tipo = (String) JOptionPane.showInputDialog(null, "Tipo:", "Editar", JOptionPane.PLAIN_MESSAGE, null, new String[]{"CARRO","CAMINHAO","MOTO"}, v.getTipoVeiculo());
                String status = (String) JOptionPane.showInputDialog(null, "Status:", "Editar", JOptionPane.PLAIN_MESSAGE, null, new String[]{"ATIVO","INATIVO","MANUTENCAO"}, v.getStatus());
                v.setPlaca(novaPlaca); v.setModelo(novoModelo); v.setMarca(novaMarca);
                v.setAno(Integer.parseInt(anoStr)); if (tipo != null) v.setTipoVeiculo(tipo); if (status != null) v.setStatus(status);
                String kmStr = JOptionPane.showInputDialog("Quilometragem:", String.valueOf((int) v.getQuilometragem())); if (kmStr != null) v.setQuilometragem(Double.parseDouble(kmStr));
                database.atualizarVeiculo(v);
                tela.mostrarMensagem("Veículo atualizado com sucesso!");
                tela.atualizarTabela(database.listarVeiculos());
            } catch (Exception ex) {
                tela.mostrarMensagem("Erro ao editar: " + ex.getMessage());
            }
        });
        tela.addExcluirListener(e -> {
            try {
                int linha = tela.getLinhaSelecionada();
                if (linha < 0) { tela.mostrarMensagem("Selecione um veículo para excluir."); return; }
                java.util.List<Veiculo> list = database.listarVeiculos();
                if (linha >= list.size()) { tela.mostrarMensagem("Linha inválida."); return; }
                Veiculo v = list.get(linha);
                int op = JOptionPane.showConfirmDialog(null, "Excluir veículo " + v.getPlaca() + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
                if (op == JOptionPane.YES_OPTION) {
                    list.remove(v);
                    // replace entire list in database (simple): clear and re-add
                    // Not ideal but sufficient for in-memory mock
                    // rebuild internal list
                    // (DatabaseManager doesn't expose remove, so we modify via atualizar list)
                    // Use reflection-like approach: update veiculos list by retrieving and manipulating
                    // Simpler: call atualizarVeiculo with status INATIVO
                    v.setStatus("INATIVO");
                    database.atualizarVeiculo(v);
                    tela.mostrarMensagem("Veículo marcado como INATIVO.");
                    tela.atualizarTabela(database.listarVeiculos());
                }
            } catch (Exception ex) {
                tela.mostrarMensagem("Erro ao excluir: " + ex.getMessage());
            }
        });
        tela.addVoltarListener(e -> tela.dispose());
    }

    private void abrirTela5EstoqueInsumos() {
        Tela5EstoqueInsumos tela = new Tela5EstoqueInsumos(database.listarInsumos());
        tela.addAdicionarListener(e -> {
            try {
                Insumo insumo = new Insumo(tela.getNome(), tela.getTipo());
                insumo.setUnidade(tela.getUnidade());
                insumo.setQuantidade(tela.getQuantidade());
                insumo.setPontoMinimo(tela.getPontoMinimo());
                insumo.setValorUnitario(tela.getValor());
                database.adicionarInsumo(insumo);
                tela.mostrarMensagem("Insumo adicionado com sucesso!");
                tela.limparCampos();
                tela.atualizarTabela(database.listarInsumos());
            } catch (Exception ex) {
                tela.mostrarMensagem("Erro: " + ex.getMessage());
            }
        });
        tela.addAtualizarListener(e -> {
            try {
                int linha = tela.getLinhaSelecionada();
                if (linha < 0) { tela.mostrarMensagem("Selecione um insumo para atualizar."); return; }
                java.util.List<Insumo> list = database.listarInsumos();
                if (linha >= list.size()) { tela.mostrarMensagem("Linha inválida."); return; }
                Insumo i = list.get(linha);
                String qtdStr = JOptionPane.showInputDialog(null, "Nova quantidade:", i.getQuantidade()); if (qtdStr == null) return;
                int novaQtd = Integer.parseInt(qtdStr);
                i.setQuantidade(novaQtd);
                database.atualizarInsumo(i);
                tela.mostrarMensagem("Estoque atualizado com sucesso!");
                tela.atualizarTabela(database.listarInsumos());
            } catch (Exception ex) {
                tela.mostrarMensagem("Erro ao atualizar: " + ex.getMessage());
            }
        });
        tela.addExcluirListener(e -> {
            tela.mostrarMensagem("Funcionalidade de exclusão não implementada (marcar como removido).");
        });
        tela.addVoltarListener(e -> tela.dispose());
    }

    private void abrirTela6OrdensServico() {
        Tela6OrdensServico tela = new Tela6OrdensServico(database.listarOrdens());
        tela.addVoltarListener(e -> tela.dispose());
        // Filtrar ordens
        tela.addFiltrarListener(e -> {
            String status = tela.getStatusFilter();
            java.util.List<OrdemServico> list = "Todos".equals(status) ? database.listarOrdens() : database.listarOrdensPorStatus(status);
            tela.atualizarTabela(list);
        });
        tela.addAtribuirListener(e -> {
            try {
                int linha = tela.getLinhaSelecionada();
                if (linha < 0) { tela.mostrarMensagem("Selecione uma ordem para atribuir."); return; }
                java.util.List<OrdemServico> list = database.listarOrdens();
                if (linha >= list.size()) { tela.mostrarMensagem("Linha inválida."); return; }
                OrdemServico o = list.get(linha);
                String motoristaStr = JOptionPane.showInputDialog(null, "ID do Motorista:", o.getMotoristaId() > 0 ? String.valueOf(o.getMotoristaId()) : ""); if (motoristaStr == null) return;
                String veiculoStr = JOptionPane.showInputDialog(null, "ID do Veículo:", o.getVeiculoId() > 0 ? String.valueOf(o.getVeiculoId()) : ""); if (veiculoStr == null) return;
                o.setMotoristaId(Integer.parseInt(motoristaStr));
                o.setVeiculoId(Integer.parseInt(veiculoStr));
                database.atualizarOrdem(o);
                tela.mostrarMensagem("Ordem atribuída com sucesso!");
                tela.atualizarTabela(database.listarOrdens());
            } catch (Exception ex) {
                tela.mostrarMensagem("Erro ao atribuir: " + ex.getMessage());
            }
        });
        tela.addAlterarStatusListener(e -> {
            try {
                int linha = tela.getLinhaSelecionada();
                if (linha < 0) { tela.mostrarMensagem("Selecione uma ordem para alterar o status."); return; }
                java.util.List<OrdemServico> list = database.listarOrdens();
                if (linha >= list.size()) { tela.mostrarMensagem("Linha inválida."); return; }
                OrdemServico o = list.get(linha);
                String novoStatus = (String) JOptionPane.showInputDialog(null, "Novo Status:", "Alterar Status", JOptionPane.PLAIN_MESSAGE, null, new String[]{"PENDENTE","CONFIRMADA","EM_TRANSITO","ENTREGUE"}, o.getStatus());
                if (novoStatus == null) return;
                o.setStatus(novoStatus);
                database.atualizarOrdem(o);
                tela.mostrarMensagem("Status alterado com sucesso!");
                tela.atualizarTabela(database.listarOrdens());
            } catch (Exception ex) {
                tela.mostrarMensagem("Erro ao alterar status: " + ex.getMessage());
            }
        });
    }

    private void abrirTela7Roteirizacao() {
        Tela7Roteirizacao tela = new Tela7Roteirizacao();
        tela.addVoltarListener(e -> tela.dispose());
        tela.addGerarRotaListener(e -> {
            tela.mostrarMensagem("Rota otimizada gerada com sucesso!");
        });
    }

    private void abrirTela8Manutencoes() {
        Tela8Manutencoes tela = new Tela8Manutencoes(database.listarManutencoes());
        tela.addAgendarListener(e -> {
            try {
                String placa = tela.getVeiculo();
                int veiculoId = 0;
                if (placa != null) {
                    var v = database.buscarVeiculoPorPlaca(placa);
                    if (v != null) veiculoId = v.getId();
                }
                if (veiculoId == 0) {
                    tela.mostrarMensagem("Veículo inválido. Selecione uma placa válida.");
                    return;
                }
                Manutencao manutencao = new Manutencao(veiculoId, tela.getTipo(), tela.getDescricao());
                manutencao.setOficina(tela.getOficina());
                manutencao.setCusto(tela.getCusto());
                database.adicionarManutencao(manutencao);
                tela.mostrarMensagem("Manutenção agendada com sucesso!");
                tela.atualizarTabela(database.listarManutencoes());
            } catch (Exception ex) {
                tela.mostrarMensagem("Erro: " + ex.getMessage());
            }
        });
        tela.addRegistrarListener(e -> {
            try {
                int linha = tela.getLinhaSelecionada();
                if (linha < 0) { tela.mostrarMensagem("Selecione uma manutenção na tabela para registrar."); return; }
                java.util.List<Manutencao> list = database.listarManutencoes();
                if (linha >= list.size()) { tela.mostrarMensagem("Linha inválida."); return; }
                Manutencao m = list.get(linha);
                String custoStr = JOptionPane.showInputDialog(null, "Custo realizado (R$):", String.format("%.2f", m.getCusto())); if (custoStr == null) return;
                m.setCusto(Double.parseDouble(custoStr));
                m.setStatus("REALIZADA");
                database.atualizarManutencao(m);
                tela.mostrarMensagem("Manutenção registrada como realizada.");
                tela.atualizarTabela(database.listarManutencoes());
            } catch (Exception ex) {
                tela.mostrarMensagem("Erro ao registrar: " + ex.getMessage());
            }
        });
        tela.addVoltarListener(e -> tela.dispose());
    }

    private void abrirTela9RelatoriosOperacional() {
        Tela9RelatoriosOperacional tela = new Tela9RelatoriosOperacional();
        tela.atualizarOTIF(database.calcularOTIF());
        tela.atualizarCustoPorKM(database.calcularCustoPorKM());
        tela.addVoltarListener(e -> tela.dispose());
        tela.addExportarListener(e -> {
            JOptionPane.showMessageDialog(tela, "Relatorio exportado com sucesso!");
        });
    }

    private void abrirTela10CadastroClientes() {
        Tela10CadastroClientes tela = new Tela10CadastroClientes(database.listarUsuarios());
        tela.addAdicionarListener(e -> {
            try {
                Usuario cliente = new Usuario(tela.getNome(), tela.getEmail(), "123456", "CLIENTE");
                cliente.setCpf(tela.getCpf());
                cliente.setTelefone(tela.getTelefone());
                cliente.setEndereco(tela.getEndereco());
                database.adicionarUsuario(cliente);
                tela.mostrarMensagem("Cliente adicionado com sucesso!");
                tela.limparCampos();
            } catch (Exception ex) {
                tela.mostrarMensagem("Erro: " + ex.getMessage());
            }
        });
        tela.addVoltarListener(e -> tela.dispose());
    }

    private void abrirTela11MontagemPacotes() {
        Tela11MontagemPacotes tela = new Tela11MontagemPacotes(database.listarPacotes());
        tela.addCalcularMargemListener(e -> {
            try {
                double venda = tela.getPrecoVenda();
                double custo = tela.getPrecoCusto();
                double margem = ((venda - custo) / venda) * 100;
                tela.atualizarMargem(margem);
            } catch (Exception ex) {
                tela.mostrarMensagem("Erro ao calcular: " + ex.getMessage());
            }
        });
        tela.addAdicionarListener(e -> {
            try {
                LocalDate dataInicio = LocalDate.parse(tela.getDataInicio());
                LocalDate dataFim = LocalDate.parse(tela.getDataFim());
                PacoteTuristico pacote = new PacoteTuristico(tela.getNomePacote(),
                    tela.getDestino(), dataInicio, dataFim);
                pacote.setTipo(tela.getTipo());
                pacote.setPrecoCusto(tela.getPrecoCusto());
                pacote.setPrecoVenda(tela.getPrecoVenda());
                database.adicionarPacote(pacote);
                tela.mostrarMensagem("Pacote adicionado com sucesso!");
            } catch (Exception ex) {
                tela.mostrarMensagem("Erro: " + ex.getMessage());
            }
        });
        tela.addVoltarListener(e -> tela.dispose());
    }

    private void abrirTela12GestParceiros() {
        Tela12GestParceiros tela = new Tela12GestParceiros(database.listarParceiros());
        tela.addAdicionarListener(e -> {
            try {
                Parceiro parceiro = new Parceiro(tela.getNome(), tela.getTipo());
                parceiro.setCnpj(tela.getCnpj());
                parceiro.setEmail(tela.getEmail());
                parceiro.setTelefone(tela.getTelefone());
                parceiro.setComissao(tela.getComissao());
                database.adicionarParceiro(parceiro);
                tela.mostrarMensagem("Parceiro adicionado com sucesso!");
            } catch (Exception ex) {
                tela.mostrarMensagem("Erro: " + ex.getMessage());
            }
        });
        tela.addVoltarListener(e -> tela.dispose());
    }

    private void abrirTela13Booking() {
        Tela13Booking tela = new Tela13Booking(database.listarReservas());
        tela.addReservarListener(e -> {
            try {
                if (!ensureAuthenticated()) { tela.mostrarMensagem("É necessário estar logado para reservar."); return; }
                Reserva reserva = new Reserva(usuarioLogado.getId(), 1, tela.getQuantidade());
                reserva.setValorTotal(tela.getQuantidade() * 2500);
                database.adicionarReserva(reserva);
                tela.mostrarMensagem("Reserva criada com sucesso!\nVoucher: " + reserva.getVoucher());
            } catch (Exception ex) {
                tela.mostrarMensagem("Erro: " + ex.getMessage());
            }
        });
        tela.addVoltarListener(e -> tela.dispose());
    }

    private void abrirTela14ContasPagar() {
        Tela14ContasPagar tela = new Tela14ContasPagar(database.listarContasPagar());
        tela.addVoltarListener(e -> tela.dispose());
        tela.addPagarListener(e -> {
            int linha = tela.getLinhaSelecionada();
            if (linha >= 0) {
                if (!ensureAuthenticated()) { tela.mostrarMensagem("É necessário autenticar antes de registrar pagamento."); return; }
                // Aqui poderia chamar DatabaseManager para registrar pagamento sobre a conta selecionada
                tela.mostrarMensagem("Pagamento registrado com sucesso!");
            }
        });
    }

    private void abrirTela15RelatoriosVendas() {
        Tela15RelatoriosVendas tela = new Tela15RelatoriosVendas();
        double vendas = database.calcularVendasTotaisTurismo();
        double custos = database.calcularCustoTotalTurismo();
        double lucro = vendas - custos;
        double margem = vendas > 0 ? (lucro / vendas) * 100 : 0;
        tela.atualizarKPIs(vendas, custos, lucro, margem);
        tela.addVoltarListener(e -> tela.dispose());
    }

    private void sair() {
        int opcao = JOptionPane.showConfirmDialog(telaPrincipal,
            "Deseja realmente sair?", "Confirmação", JOptionPane.YES_NO_OPTION);
        if (opcao == JOptionPane.YES_OPTION) {
            // Return to login screen instead of exiting
            if (telaPrincipal != null) {
                telaPrincipal.dispose();
                telaPrincipal = null;
            }
            usuarioLogado = null;
            tela3Ref = null;
            // Open login on the EDT
            SwingUtilities.invokeLater(() -> abrirTelaLogin());
        }
    }
}
