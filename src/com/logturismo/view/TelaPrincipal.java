package com.logturismo.view;

import com.logturismo.model.Usuario;
import java.awt.*;
import java.awt.event.ActionListener;
import javax.swing.*;

public class TelaPrincipal extends JFrame {
    private JButton btn1OrcamentoFrete;
    private JButton btn2VitrinePacotes;
    private JButton btn3AcompanhamentoPedidos;
    private JButton btn4CadastroVeiculos;
    private JButton btn5EstoqueInsumos;
    private JButton btn6OrdensServico;
    private JButton btn7Roteirizacao;
    private JButton btn8Manutencoes;
    private JButton btn9RelatoriosOperacional;
    private JButton btn10CadastroClientes;
    private JButton btn11MontagemPacotes;
    private JButton btn12GestParceiros;
    private JButton btn13Booking;
    private JButton btn14ContasPagar;
    private JButton btn15RelatoriosVendas;
    private JButton btnSair;
    private JLabel labelUsuario;
    private Usuario usuarioLogado;

    public TelaPrincipal(Usuario usuario) {
        this.usuarioLogado = usuario;
        setTitle("LogTurismo - Sistema de Logística e Turismo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 750);
        setLocationRelativeTo(null);
        setResizable(true);

        // Painel superior com dados do usuário
        JPanel panelTop = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 10));
        panelTop.setBackground(new Color(70, 130, 180));
        labelUsuario = new JLabel("Usuário: " + usuario.getNome() + " (" + usuario.getTipo() + ")");
        labelUsuario.setFont(new Font("Arial", Font.BOLD, 12));
        labelUsuario.setForeground(Color.WHITE);
        btnSair = new JButton("Sair");
        btnSair.setBackground(new Color(200, 50, 50));
        btnSair.setForeground(Color.WHITE);
        panelTop.add(labelUsuario);
        panelTop.add(btnSair);

        // Painel central com os botões das telas
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new GridLayout(5, 3, 10, 10));
        panelCentral.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelCentral.setBackground(Color.WHITE);

        // Módulo Cliente - Cores verdes
        btn1OrcamentoFrete = criarBotao("1. Orçamento de Frete", new Color(100, 160, 100));
        btn2VitrinePacotes = criarBotao("2. Vitrine de Pacotes", new Color(100, 160, 100));
        btn3AcompanhamentoPedidos = criarBotao("3. Meus Pedidos/Reservas", new Color(100, 160, 100));

        // Módulo Logística - Cores azuis
        btn4CadastroVeiculos = criarBotao("4. Cadastro de Veículos", new Color(70, 130, 180));
        btn5EstoqueInsumos = criarBotao("5. Estoque de Insumos", new Color(70, 130, 180));
        btn6OrdensServico = criarBotao("6. Ordens de Serviço", new Color(70, 130, 180));
        btn7Roteirizacao = criarBotao("7. Roteirização", new Color(70, 130, 180));
        btn8Manutencoes = criarBotao("8. Manutenções", new Color(70, 130, 180));
        btn9RelatoriosOperacional = criarBotao("9. Relatórios (OTIF)", new Color(70, 130, 180));

        // Módulo Turismo - Cores roxas
        btn10CadastroClientes = criarBotao("10. Cadastro de Clientes", new Color(160, 100, 160));
        btn11MontagemPacotes = criarBotao("11. Montagem de Pacotes", new Color(160, 100, 160));
        btn12GestParceiros = criarBotao("12. Gestão de Parceiros", new Color(160, 100, 160));
        btn13Booking = criarBotao("13. Booking de Reservas", new Color(160, 100, 160));
        btn14ContasPagar = criarBotao("14. Contas a Pagar", new Color(160, 100, 160));
        btn15RelatoriosVendas = criarBotao("15. Relatórios de Vendas", new Color(160, 100, 160));

        panelCentral.add(btn1OrcamentoFrete);
        panelCentral.add(btn2VitrinePacotes);
        panelCentral.add(btn3AcompanhamentoPedidos);
        panelCentral.add(btn4CadastroVeiculos);
        panelCentral.add(btn5EstoqueInsumos);
        panelCentral.add(btn6OrdensServico);
        panelCentral.add(btn7Roteirizacao);
        panelCentral.add(btn8Manutencoes);
        panelCentral.add(btn9RelatoriosOperacional);
        panelCentral.add(btn10CadastroClientes);
        panelCentral.add(btn11MontagemPacotes);
        panelCentral.add(btn12GestParceiros);
        panelCentral.add(btn13Booking);
        panelCentral.add(btn14ContasPagar);
        panelCentral.add(btn15RelatoriosVendas);

        add(panelTop, BorderLayout.NORTH);
        add(new JScrollPane(panelCentral), BorderLayout.CENTER);

        setVisible(true);
    }

    private JButton criarBotao(String texto, Color cor) {
        JButton btn = new JButton(texto);
        btn.setBackground(cor);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // Métodos para adicionar listeners aos botões
    public void addBtn1Listener(ActionListener listener) { btn1OrcamentoFrete.addActionListener(listener); }
    public void addBtn2Listener(ActionListener listener) { btn2VitrinePacotes.addActionListener(listener); }
    public void addBtn3Listener(ActionListener listener) { btn3AcompanhamentoPedidos.addActionListener(listener); }
    public void addBtn4Listener(ActionListener listener) { btn4CadastroVeiculos.addActionListener(listener); }
    public void addBtn5Listener(ActionListener listener) { btn5EstoqueInsumos.addActionListener(listener); }
    public void addBtn6Listener(ActionListener listener) { btn6OrdensServico.addActionListener(listener); }
    public void addBtn7Listener(ActionListener listener) { btn7Roteirizacao.addActionListener(listener); }
    public void addBtn8Listener(ActionListener listener) { btn8Manutencoes.addActionListener(listener); }
    public void addBtn9Listener(ActionListener listener) { btn9RelatoriosOperacional.addActionListener(listener); }
    public void addBtn10Listener(ActionListener listener) { btn10CadastroClientes.addActionListener(listener); }
    public void addBtn11Listener(ActionListener listener) { btn11MontagemPacotes.addActionListener(listener); }
    public void addBtn12Listener(ActionListener listener) { btn12GestParceiros.addActionListener(listener); }
    public void addBtn13Listener(ActionListener listener) { btn13Booking.addActionListener(listener); }
    public void addBtn14Listener(ActionListener listener) { btn14ContasPagar.addActionListener(listener); }
    public void addBtn15Listener(ActionListener listener) { btn15RelatoriosVendas.addActionListener(listener); }
    public void addBtnSairListener(ActionListener listener) { btnSair.addActionListener(listener); }

    public Usuario getUsuarioLogado() {
        return usuarioLogado;
    }

    // Show only client-facing modules (buttons 1-3)
    public void showOnlyClientModules() {
        btn4CadastroVeiculos.setVisible(false);
        btn5EstoqueInsumos.setVisible(false);
        btn6OrdensServico.setVisible(false);
        btn7Roteirizacao.setVisible(false);
        btn8Manutencoes.setVisible(false);
        btn9RelatoriosOperacional.setVisible(false);
        btn10CadastroClientes.setVisible(false);
        btn11MontagemPacotes.setVisible(false);
        btn12GestParceiros.setVisible(false);
        btn13Booking.setVisible(false);
        btn14ContasPagar.setVisible(false);
        btn15RelatoriosVendas.setVisible(false);
    }
}
