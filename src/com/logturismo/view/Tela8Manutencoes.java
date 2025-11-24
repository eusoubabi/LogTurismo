package com.logturismo.view;

import com.logturismo.model.Manutencao;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Tela8Manutencoes extends JFrame {
    private JComboBox<String> veiculoFilter, tipoCombo;
    private JTextField descricaoField, oficinField, custoField;
    private JButton agendarButton, registrarButton, voltarButton;
    private JTable manutencaoTable;
    private DefaultTableModel tableModel;

    public Tela8Manutencoes(List<Manutencao> manutencoes) {
        setTitle("Gestão de Manutenções e Custos Operacionais");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);

        // Painel de formulário
        JPanel panelForm = new JPanel();
        panelForm.setLayout(new GridLayout(4, 4, 10, 10));
        panelForm.setBorder(BorderFactory.createTitledBorder("Nova Manutenção"));
        panelForm.setBackground(Color.WHITE);

        panelForm.add(new JLabel("Veículo:"));
        veiculoFilter = new JComboBox<>(new String[]{"ABC1234", "XYZ9876"});
        panelForm.add(veiculoFilter);

        panelForm.add(new JLabel("Tipo:"));
        tipoCombo = new JComboBox<>(new String[]{"PREVENTIVA", "CORRETIVA"});
        panelForm.add(tipoCombo);

        panelForm.add(new JLabel("Descrição:"));
        descricaoField = new JTextField();
        panelForm.add(descricaoField);

        panelForm.add(new JLabel("Oficina:"));
        oficinField = new JTextField();
        panelForm.add(oficinField);

        panelForm.add(new JLabel("Custo (R$):"));
        custoField = new JTextField();
        panelForm.add(custoField);

        // Painel de botões
        JPanel panelBotoes = new JPanel();
        panelBotoes.setBackground(Color.WHITE);

        agendarButton = new JButton("Agendar");
        agendarButton.setBackground(new Color(100, 160, 100));
        agendarButton.setForeground(Color.WHITE);

        registrarButton = new JButton("Registrar Realizada");
        registrarButton.setBackground(new Color(70, 130, 180));
        registrarButton.setForeground(Color.WHITE);

        voltarButton = new JButton("Voltar");
        voltarButton.setBackground(new Color(200, 100, 100));
        voltarButton.setForeground(Color.WHITE);

        panelBotoes.add(agendarButton);
        panelBotoes.add(registrarButton);
        panelBotoes.add(voltarButton);
        panelForm.add(panelBotoes);

        // Tabela de manutenções
        String[] colunas = {"ID", "Veículo", "Tipo", "Descrição", "Data", "Status", "Custo"};
        tableModel = new DefaultTableModel(colunas, 0);
        manutencaoTable = new JTable(tableModel);
        manutencaoTable.setRowHeight(25);
        atualizarTabela(manutencoes);

        JScrollPane scrollPane = new JScrollPane(manutencaoTable);

        add(panelForm, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    public void atualizarTabela(List<Manutencao> manutencoes) {
        tableModel.setRowCount(0);
        for (Manutencao m : manutencoes) {
            tableModel.addRow(new Object[]{
                m.getId(), "Veículo " + m.getVeiculoId(), m.getTipo(),
                m.getDescricao(), m.getDataManutencao(), m.getStatus(),
                String.format("R$ %.2f", m.getCusto())
            });
        }
    }

    public int getLinhaSelecionada() {
        return manutencaoTable.getSelectedRow();
    }

    public void addAgendarListener(ActionListener listener) {
        agendarButton.addActionListener(listener);
    }

    public void addRegistrarListener(ActionListener listener) {
        registrarButton.addActionListener(listener);
    }

    public void addVoltarListener(ActionListener listener) {
        voltarButton.addActionListener(listener);
    }

    public String getVeiculo() { return (String) veiculoFilter.getSelectedItem(); }
    public String getTipo() { return (String) tipoCombo.getSelectedItem(); }
    public String getDescricao() { return descricaoField.getText(); }
    public String getOficina() { return oficinField.getText(); }
    public double getCusto() { return Double.parseDouble(custoField.getText()); }

    public void mostrarMensagem(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }
}
