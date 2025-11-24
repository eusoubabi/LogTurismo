package com.logturismo.view;

import com.logturismo.model.OrdemServico;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Tela6OrdensServico extends JFrame {
    private JComboBox<String> statusFilter;
    private JButton atribuirButton, alterarStatusButton, filtrarButton, voltarButton;
    private JTable ordensTable;
    private DefaultTableModel tableModel;

    public Tela6OrdensServico(List<OrdemServico> ordens) {
        setTitle("Gestão de Ordens de Serviço");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 650);
        setLocationRelativeTo(null);

        // Painel de filtros
        JPanel panelFiltros = new JPanel();
        panelFiltros.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));
        panelFiltros.setBackground(new Color(70, 130, 180));
        panelFiltros.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel labelStatus = new JLabel("Status:");
        labelStatus.setForeground(Color.WHITE);
        labelStatus.setFont(new Font("Arial", Font.BOLD, 11));
        statusFilter = new JComboBox<>(new String[]{"Todos", "PENDENTE", "CONFIRMADA", "EM_TRANSITO", "ENTREGUE"});
        statusFilter.setBackground(Color.WHITE);

        filtrarButton = new JButton("Filtrar");
        filtrarButton.setBackground(new Color(100, 160, 100));
        filtrarButton.setForeground(Color.WHITE);

        panelFiltros.add(labelStatus);
        panelFiltros.add(statusFilter);
        panelFiltros.add(filtrarButton);

        // Tabela de ordens
        String[] colunas = {"ID", "Cliente", "Origem", "Destino", "Status", "Data Prevista", "Motorista", "Veículo", "Valor"};
        tableModel = new DefaultTableModel(colunas, 0);
        ordensTable = new JTable(tableModel);
        ordensTable.setRowHeight(25);
        ordensTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        atualizarTabela(ordens);

        JScrollPane scrollPane = new JScrollPane(ordensTable);

        // Painel de botões
        JPanel panelBotoes = new JPanel();
        panelBotoes.setBackground(Color.WHITE);
        panelBotoes.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        atribuirButton = new JButton("Atribuir Motorista/Veículo");
        atribuirButton.setBackground(new Color(70, 130, 180));
        atribuirButton.setForeground(Color.WHITE);

        alterarStatusButton = new JButton("Alterar Status");
        alterarStatusButton.setBackground(new Color(100, 160, 100));
        alterarStatusButton.setForeground(Color.WHITE);

        voltarButton = new JButton("Voltar");
        voltarButton.setBackground(new Color(200, 100, 100));
        voltarButton.setForeground(Color.WHITE);

        panelBotoes.add(atribuirButton);
        panelBotoes.add(alterarStatusButton);
        panelBotoes.add(voltarButton);

        add(panelFiltros, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panelBotoes, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void atualizarTabela(List<OrdemServico> ordens) {
        tableModel.setRowCount(0);
        for (OrdemServico o : ordens) {
            tableModel.addRow(new Object[]{
                o.getId(), o.getClienteId(), o.getOrigem(), o.getDestino(),
                o.getStatus(), o.getDataEntregaPrevista(),
                o.getMotoristaId() > 0 ? "Motorista " + o.getMotoristaId() : "Não atribuído",
                o.getVeiculoId() > 0 ? "Veículo " + o.getVeiculoId() : "Não atribuído",
                String.format("R$ %.2f", o.getValorfrete())
            });
        }
    }

    public void addAtribuirListener(ActionListener listener) {
        atribuirButton.addActionListener(listener);
    }

    public void addAlterarStatusListener(ActionListener listener) {
        alterarStatusButton.addActionListener(listener);
    }

    public void addFiltrarListener(ActionListener listener) {
        filtrarButton.addActionListener(listener);
    }

    public void addVoltarListener(ActionListener listener) {
        voltarButton.addActionListener(listener);
    }

    public String getStatusFilter() {
        return (String) statusFilter.getSelectedItem();
    }

    public int getLinhaSelecionada() {
        return ordensTable.getSelectedRow();
    }

    public void mostrarMensagem(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }
}
