package com.logturismo.view;

import java.awt.*;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Tela9RelatoriosOperacional extends JFrame {
    private JTabbedPane abas;
    private JTable otifTable, custosTable, utilizacaoTable;
    private JButton exportarButton, voltarButton;
    private JLabel otifLabel, custoPorKmLabel, utilizacaoLabel;

    public Tela9RelatoriosOperacional() {
        setTitle("Relatórios de Desempenho Operacional");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);

        // Painel superior com KPIs
        JPanel panelKPIs = new JPanel();
        panelKPIs.setLayout(new GridLayout(1, 3, 20, 10));
        panelKPIs.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panelKPIs.setBackground(new Color(240, 240, 240));

        // Card OTIF
        JPanel cardOTIF = criarCardKPI("OTIF (On-Time In-Full)", "97.5%", new Color(70, 130, 180));
        otifLabel = (JLabel) cardOTIF.getComponent(1);

        // Card Custo por KM
        JPanel cardCusto = criarCardKPI("Custo por KM", "R$ 3.50", new Color(100, 160, 100));
        custoPorKmLabel = (JLabel) cardCusto.getComponent(1);

        // Card Utilização da Frota
        JPanel cardUtil = criarCardKPI("Utilização da Frota", "85%", new Color(160, 100, 160));
        utilizacaoLabel = (JLabel) cardUtil.getComponent(1);

        panelKPIs.add(cardOTIF);
        panelKPIs.add(cardCusto);
        panelKPIs.add(cardUtil);

        // Abas de detalhes
        abas = new JTabbedPane();

        // Aba OTIF
        String[] colunasOTIF = {"ID Pedido", "Status", "Data Prevista", "Data Real", "No Prazo", "Completo"};
        DefaultTableModel modeloOTIF = new DefaultTableModel(colunasOTIF, 0);
        otifTable = new JTable(modeloOTIF);
        otifTable.setRowHeight(25);
        adicionarDadosOTIF(modeloOTIF);
        abas.addTab("OTIF Details", new JScrollPane(otifTable));

        // Aba Custos
        String[] colunasCustos = {"Veículo", "Quilometragem", "Combustível", "Manutenção", "Total"};
        DefaultTableModel modeloCustos = new DefaultTableModel(colunasCustos, 0);
        custosTable = new JTable(modeloCustos);
        custosTable.setRowHeight(25);
        adicionarDadosCustos(modeloCustos);
        abas.addTab("Custos Operacionais", new JScrollPane(custosTable));

        // Aba Utilização
        String[] colunasUtil = {"Veículo", "Viagens/Mês", "Dias Ativos", "Dias Manutenção", "Taxa Utilização"};
        DefaultTableModel modeloUtil = new DefaultTableModel(colunasUtil, 0);
        utilizacaoTable = new JTable(modeloUtil);
        utilizacaoTable.setRowHeight(25);
        adicionarDadosUtilizacao(modeloUtil);
        abas.addTab("Utilização da Frota", new JScrollPane(utilizacaoTable));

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

    private JPanel criarCardKPI(String titulo, String valor, Color cor) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(cor);
        card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel tituloLabel = new JLabel(titulo);
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 12));
        tituloLabel.setForeground(Color.WHITE);
        tituloLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel valorLabel = new JLabel(valor);
        valorLabel.setFont(new Font("Arial", Font.BOLD, 28));
        valorLabel.setForeground(Color.WHITE);
        valorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(Box.createVerticalStrut(10));
        card.add(tituloLabel);
        card.add(Box.createVerticalStrut(15));
        card.add(valorLabel);
        card.add(Box.createVerticalStrut(10));

        return card;
    }

    private void adicionarDadosOTIF(DefaultTableModel modelo) {
        modelo.addRow(new Object[]{1, "ENTREGUE", "2025-11-25", "2025-11-25", "✓", "✓"});
        modelo.addRow(new Object[]{2, "ENTREGUE", "2025-11-23", "2025-11-24", "✗", "✓"});
        modelo.addRow(new Object[]{3, "EM_TRANSITO", "2025-11-27", "-", "-", "-"});
        modelo.addRow(new Object[]{4, "ENTREGUE", "2025-11-22", "2025-11-22", "✓", "✓"});
    }

    private void adicionarDadosCustos(DefaultTableModel modelo) {
        modelo.addRow(new Object[]{"ABC1234", "45000", "R$ 3500", "R$ 2100", "R$ 5600"});
        modelo.addRow(new Object[]{"XYZ9876", "78000", "R$ 5200", "R$ 3400", "R$ 8600"});
    }

    private void adicionarDadosUtilizacao(DefaultTableModel modelo) {
        modelo.addRow(new Object[]{"ABC1234", "8", "20", "2", "90%"});
        modelo.addRow(new Object[]{"XYZ9876", "6", "18", "4", "72%"});
    }

    public void addExportarListener(ActionListener listener) {
        exportarButton.addActionListener(listener);
    }

    public void addVoltarListener(ActionListener listener) {
        voltarButton.addActionListener(listener);
    }

    public void atualizarOTIF(double otif) {
        otifLabel.setText(String.format("%.1f%%", otif));
    }

    public void atualizarCustoPorKM(double custo) {
        custoPorKmLabel.setText("R$ " + String.format("%.2f", custo));
    }
}
