package com.logturismo.view;

import com.logturismo.model.OrcamentoFrete;
import java.awt.*;
import java.awt.event.ActionListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Tela1OrcamentoFrete extends JFrame {
    private JTextField origemField, destinoField, pesoField, comprimentoField, larguraField, alturaField;
    private JComboBox<String> urgenciaCombo;
    private JButton solicitarButton, voltarButton;
    private JTable resultadosTable;
    private DefaultTableModel tableModel;

    public Tela1OrcamentoFrete() {
        setTitle("Orçamento Rápido de Frete");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        JPanel panelFormulario = new JPanel();
        panelFormulario.setLayout(new GridLayout(8, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Dados do Frete"));
        panelFormulario.setBackground(Color.WHITE);

        panelFormulario.add(new JLabel("Origem:"));
        origemField = new JTextField("São Paulo");
        panelFormulario.add(origemField);

        panelFormulario.add(new JLabel("Destino:"));
        destinoField = new JTextField("Rio de Janeiro");
        panelFormulario.add(destinoField);

        panelFormulario.add(new JLabel("Peso (kg):"));
        pesoField = new JTextField("500");
        panelFormulario.add(pesoField);

        panelFormulario.add(new JLabel("Comprimento (cm):"));
        comprimentoField = new JTextField("100");
        panelFormulario.add(comprimentoField);

        panelFormulario.add(new JLabel("Largura (cm):"));
        larguraField = new JTextField("80");
        panelFormulario.add(larguraField);

        panelFormulario.add(new JLabel("Altura (cm):"));
        alturaField = new JTextField("60");
        panelFormulario.add(alturaField);

        panelFormulario.add(new JLabel("Urgência:"));
        urgenciaCombo = new JComboBox<>(new String[]{"NORMAL", "URGENTE", "EXPRESS"});
        panelFormulario.add(urgenciaCombo);

        JPanel panelBotoes = new JPanel();
        panelBotoes.setBackground(Color.WHITE);
        solicitarButton = new JButton("Solicitar Orçamento");
        solicitarButton.setBackground(new Color(100, 160, 100));
        solicitarButton.setForeground(Color.WHITE);
        voltarButton = new JButton("Voltar");
        voltarButton.setBackground(new Color(200, 100, 100));
        voltarButton.setForeground(Color.WHITE);
        panelBotoes.add(solicitarButton);
        panelBotoes.add(voltarButton);
        panelFormulario.add(panelBotoes);
        panelFormulario.add(new JLabel());

        // Tabela de resultados (selecionar opção para habilitar solicitar)
        String[] colunas = {"Opção", "Prazo (dias)", "Valor (R$)"};
        tableModel = new DefaultTableModel(colunas, 0);
        resultadosTable = new JTable(tableModel);
        resultadosTable.setRowHeight(25);

        // Adicionar linhas de exemplo
        tableModel.addRow(new Object[]{"Econômico", "5-7", "850,00"});
        tableModel.addRow(new Object[]{"Normal", "3-4", "1200,00"});
        tableModel.addRow(new Object[]{"Expresso", "1-2", "2500,00"});

        // Solicitar só quando uma opção estiver selecionada
        solicitarButton.setEnabled(false);
        resultadosTable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                boolean selected = resultadosTable.getSelectedRow() >= 0;
                solicitarButton.setEnabled(selected);
            }
        });

        JScrollPane scrollPane = new JScrollPane(resultadosTable);

        add(panelFormulario, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    public String getOrigem() { return origemField.getText(); }
    public String getDestino() { return destinoField.getText(); }
    public double getPeso() { return Double.parseDouble(pesoField.getText()); }
    public double getComprimento() { return Double.parseDouble(comprimentoField.getText()); }
    public double getLargura() { return Double.parseDouble(larguraField.getText()); }
    public double getAltura() { return Double.parseDouble(alturaField.getText()); }
    public String getUrgencia() { return (String) urgenciaCombo.getSelectedItem(); }

    public void addSolicitarListener(ActionListener listener) {
        solicitarButton.addActionListener(listener);
    }

    public String getOpcaoSelecionada() {
        int r = resultadosTable.getSelectedRow();
        if (r >= 0) return (String) tableModel.getValueAt(r, 0);
        return null;
    }

    public void addVoltarListener(ActionListener listener) {
        voltarButton.addActionListener(listener);
    }

    public void mostrarOrcamento(OrcamentoFrete orcamento) {
        JOptionPane.showMessageDialog(this,
            "Orçamento criado com sucesso!\n" +
            "Valor: R$ " + String.format("%.2f", orcamento.getValor()) + "\n" +
            "Prazo: " + orcamento.getDiasPrazo() + " dias\n" +
            "Válido até: " + orcamento.getDataExpiracao(),
            "Sucesso", JOptionPane.INFORMATION_MESSAGE);
    }

    public void mostrarErro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
    }
}
