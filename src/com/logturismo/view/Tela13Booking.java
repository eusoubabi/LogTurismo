package com.logturismo.view;

import com.logturismo.model.Reserva;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class Tela13Booking extends JFrame {
    private JComboBox<String> pacoteCombo, clienteCombo;
    private JTextField quantidadeField, dataReservaField;
    private JButton reservarButton, confirmarButton, cancelarButton, voltarButton;
    private JTable reservasTable;
    private DefaultTableModel tableModel;
    private JLabel totalLabel;

    public Tela13Booking(List<Reserva> reservas) {
        setTitle("Gestão de Reservas e Vendas (Booking)");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);

        // Painel de formulário
        JPanel panelForm = new JPanel();
        panelForm.setLayout(new GridLayout(2, 6, 10, 10));
        panelForm.setBorder(BorderFactory.createTitledBorder("Nova Reserva"));
        panelForm.setBackground(Color.WHITE);

        panelForm.add(new JLabel("Cliente:"));
        clienteCombo = new JComboBox<>(new String[]{"João Silva", "Maria Santos", "Pedro Costa"});
        panelForm.add(clienteCombo);

        panelForm.add(new JLabel("Pacote:"));
        pacoteCombo = new JComboBox<>(new String[]{"Praia Paradise - Cancún", "Machu Picchu Express - Peru", "Rio de Janeiro 5 dias"});
        panelForm.add(pacoteCombo);

        panelForm.add(new JLabel("Quantidade de Pessoas:"));
        quantidadeField = new JTextField("1");
        panelForm.add(quantidadeField);

        panelForm.add(new JLabel("Data da Reserva:"));
        dataReservaField = new JTextField("2025-11-24");
        panelForm.add(dataReservaField);

        panelForm.add(new JLabel("Total:"));
        totalLabel = new JLabel("R$ 2.500,00");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 12));
        totalLabel.setForeground(new Color(0, 128, 0));
        panelForm.add(totalLabel);

        // Painel de botões
        JPanel panelBotoes = new JPanel();
        panelBotoes.setBackground(Color.WHITE);

        reservarButton = new JButton("Criar Reserva");
        reservarButton.setBackground(new Color(100, 160, 100));
        reservarButton.setForeground(Color.WHITE);

        confirmarButton = new JButton("Confirmar Reserva");
        confirmarButton.setBackground(new Color(70, 130, 180));
        confirmarButton.setForeground(Color.WHITE);

        cancelarButton = new JButton("Cancelar Reserva");
        cancelarButton.setBackground(new Color(200, 100, 100));
        cancelarButton.setForeground(Color.WHITE);

        voltarButton = new JButton("Voltar");
        voltarButton.setBackground(new Color(150, 150, 150));
        voltarButton.setForeground(Color.WHITE);

        panelBotoes.add(reservarButton);
        panelBotoes.add(confirmarButton);
        panelBotoes.add(cancelarButton);
        panelBotoes.add(voltarButton);
        panelForm.add(panelBotoes);

        // Tabela de reservas
        String[] colunas = {"ID", "Cliente", "Pacote", "Pessoas", "Data Reserva", "Status", "Total", "Voucher"};
        tableModel = new DefaultTableModel(colunas, 0);
        reservasTable = new JTable(tableModel);
        reservasTable.setRowHeight(25);
        atualizarTabela(reservas);

        JScrollPane scrollPane = new JScrollPane(reservasTable);

        add(panelForm, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    private void atualizarTabela(List<Reserva> reservas) {
        tableModel.setRowCount(0);
        for (Reserva r : reservas) {
            tableModel.addRow(new Object[]{
                r.getId(), "Cliente " + r.getClienteId(), "Pacote " + r.getPacoteTuristicoId(),
                r.getQuantidadePassageiros(), r.getDataReserva(), r.getStatus(),
                String.format("R$ %.2f", r.getValorTotal()), r.getVoucher() != null ? "✓" : "-"
            });
        }
    }

    public void addReservarListener(ActionListener listener) {
        reservarButton.addActionListener(listener);
    }

    public void addConfirmarListener(ActionListener listener) {
        confirmarButton.addActionListener(listener);
    }

    public void addCancelarListener(ActionListener listener) {
        cancelarButton.addActionListener(listener);
    }

    public void addVoltarListener(ActionListener listener) {
        voltarButton.addActionListener(listener);
    }

    public String getClienteCombo() { return (String) clienteCombo.getSelectedItem(); }
    public String getPacoteCombo() { return (String) pacoteCombo.getSelectedItem(); }
    public int getQuantidade() { return Integer.parseInt(quantidadeField.getText()); }

    public void atualizarTotal(double valor) {
        totalLabel.setText("R$ " + String.format("%.2f", valor));
    }

    public void mostrarMensagem(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }
}
