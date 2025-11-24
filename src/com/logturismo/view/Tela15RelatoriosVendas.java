package com.logturismo.view;

import java.awt.*;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Tela15RelatoriosVendas extends JFrame {
    private JTabbedPane abas;
    private JTable vendaTable, lucroTable;
    private JButton exportarButton, voltarButton;
    private JLabel vendasTotalLabel, custototalLabel, lucroTotalLabel, margemMediaLabel;

    public Tela15RelatoriosVendas() {
        setTitle("Relatórios de Vendas e Rentabilidade");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 750);
        setLocationRelativeTo(null);

        // Painel superior com KPIs de vendas
        JPanel panelKPIs = new JPanel();
        panelKPIs.setLayout(new GridLayout(1, 4, 15, 10));
        panelKPIs.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panelKPIs.setBackground(new Color(240, 240, 240));

        JPanel cardVendas = criarCardVendas("Vendas Totais", "R$ 125.800,00", new Color(70, 130, 180));
        vendasTotalLabel = (JLabel) cardVendas.getComponent(1);

        JPanel cardCusto = criarCardVendas("Custo Total", "R$ 75.600,00", new Color(160, 100, 160));
        custototalLabel = (JLabel) cardCusto.getComponent(1);

        JPanel cardLucro = criarCardVendas("Lucro Bruto", "R$ 50.200,00", new Color(100, 160, 100));
        lucroTotalLabel = (JLabel) cardLucro.getComponent(1);

        JPanel cardMargem = criarCardVendas("Margem Média", "39.9%", new Color(255, 165, 0));
        margemMediaLabel = (JLabel) cardMargem.getComponent(1);

        panelKPIs.add(cardVendas);
        panelKPIs.add(cardCusto);
        panelKPIs.add(cardLucro);
        panelKPIs.add(cardMargem);

        // Abas
        abas = new JTabbedPane();

        // Aba Vendas por Período
        String[] colunasVendas = {"Período", "Pacote", "Quantidade", "Preço Unit.", "Receita", "Clientes"};
        DefaultTableModel modeloVendas = new DefaultTableModel(colunasVendas, 0);
        vendaTable = new JTable(modeloVendas);
        vendaTable.setRowHeight(25);
        adicionarDadosVendas(modeloVendas);
        abas.addTab("Vendas por Período", new JScrollPane(vendaTable));

        // Aba Rentabilidade por Pacote
        String[] colunasLucro = {"Pacote", "Preço Venda", "Custo Compra", "Lucro Unit.", "Qtd Vendida", "Lucro Total", "Margem %"};
        DefaultTableModel modeloLucro = new DefaultTableModel(colunasLucro, 0);
        lucroTable = new JTable(modeloLucro);
        lucroTable.setRowHeight(25);
        adicionarDadosLucro(modeloLucro);
        abas.addTab("Rentabilidade por Pacote", new JScrollPane(lucroTable));

        // Painel de botões
        JPanel panelBotoes = new JPanel();
        panelBotoes.setBackground(Color.WHITE);

        exportarButton = new JButton("Exportar Relatório");
        exportarButton.setBackground(new Color(70, 130, 180));
        exportarButton.setForeground(Color.WHITE);

        voltarButton = new JButton("Voltar");
        voltarButton.setBackground(new Color(200, 100, 100));
        voltarButton.setForeground(Color.WHITE);

        panelBotoes.add(exportarButton);
        panelBotoes.add(voltarButton);

        add(panelKPIs, BorderLayout.NORTH);
        add(abas, BorderLayout.CENTER);
        add(panelBotoes, BorderLayout.SOUTH);

        setVisible(true);
    }

    private JPanel criarCardVendas(String titulo, String valor, Color cor) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(cor);
        card.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel tituloLabel = new JLabel(titulo);
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 11));
        tituloLabel.setForeground(Color.WHITE);
        tituloLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel valorLabel = new JLabel(valor);
        valorLabel.setFont(new Font("Arial", Font.BOLD, 22));
        valorLabel.setForeground(Color.WHITE);
        valorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(Box.createVerticalStrut(5));
        card.add(tituloLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(valorLabel);
        card.add(Box.createVerticalStrut(5));

        return card;
    }

    private void adicionarDadosVendas(DefaultTableModel modelo) {
        modelo.addRow(new Object[]{"Dezembro 2025", "Praia Paradise Cancún", "8", "R$ 4.500", "R$ 36.000", "8"});
        modelo.addRow(new Object[]{"Dezembro 2025", "Rio de Janeiro 5 Dias", "5", "R$ 3.200", "R$ 16.000", "15"});
        modelo.addRow(new Object[]{"Janeiro 2026", "Machu Picchu Experience", "3", "R$ 5.200", "R$ 15.600", "12"});
        modelo.addRow(new Object[]{"Janeiro 2026", "Conferência Empresarial", "12", "R$ 1.800", "R$ 21.600", "36"});
        modelo.addRow(new Object[]{"Novembro 2025", "Praia Paradise Cancún", "4", "R$ 4.500", "R$ 18.000", "4"});
        modelo.addRow(new Object[]{"Novembro 2025", "Rio de Janeiro 5 Dias", "6", "R$ 3.200", "R$ 19.200", "18"});
    }

    private void adicionarDadosLucro(DefaultTableModel modelo) {
        modelo.addRow(new Object[]{"Praia Paradise Cancún", "R$ 4.500", "R$ 1.800", "R$ 2.700", "12", "R$ 32.400", "60,0%"});
        modelo.addRow(new Object[]{"Machu Picchu Experience", "R$ 5.200", "R$ 3.500", "R$ 1.700", "3", "R$ 5.100", "32,7%"});
        modelo.addRow(new Object[]{"Rio de Janeiro 5 Dias", "R$ 3.200", "R$ 1.800", "R$ 1.400", "11", "R$ 15.400", "43,8%"});
        modelo.addRow(new Object[]{"Conferência Empresarial", "R$ 1.800", "R$ 1.200", "R$ 600", "12", "R$ 7.200", "33,3%"});
    }

    public void addExportarListener(ActionListener listener) {
        exportarButton.addActionListener(listener);
    }

    public void addVoltarListener(ActionListener listener) {
        voltarButton.addActionListener(listener);
    }

    public void atualizarKPIs(double vendas, double custos, double lucro, double margem) {
        vendasTotalLabel.setText("R$ " + String.format("%.2f", vendas));
        custototalLabel.setText("R$ " + String.format("%.2f", custos));
        lucroTotalLabel.setText("R$ " + String.format("%.2f", lucro));
        margemMediaLabel.setText(String.format("%.1f%%", margem));
    }
}
