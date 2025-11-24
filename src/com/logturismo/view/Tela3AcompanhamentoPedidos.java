package com.logturismo.view;

import com.logturismo.model.OrcamentoFrete;
import com.logturismo.model.Reserva;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Tela3AcompanhamentoPedidos extends JFrame {
    private JTabbedPane abas;
    private JTable tabelaFretes;
    private JTable tabelaReservas;
    private DefaultTableModel modeloFretes;
    private DefaultTableModel modeloReservas;
    private JButton voltarButton;

    public Tela3AcompanhamentoPedidos() {
        setTitle("Acompanhamento de Pedidos/Reservas - Minhas Compras");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        // Painel superior
        JPanel panelTop = new JPanel();
        panelTop.setBackground(new Color(70, 130, 180));
        panelTop.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titulo = new JLabel("Minhas Compras");
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        titulo.setForeground(Color.WHITE);
        panelTop.add(titulo);

        // Abas
        abas = new JTabbedPane();
        abas.setBackground(Color.WHITE);

        // Aba de Fretes
        String[] colunasFretes = {"ID", "Origem", "Destino", "Status", "Data Prevista", "Valor"};
        modeloFretes = new DefaultTableModel(colunasFretes, 0);
        tabelaFretes = new JTable(modeloFretes);
        tabelaFretes.setRowHeight(25);
        adicionarDadosFretes(modeloFretes);
        abas.addTab("Fretes", new JScrollPane(tabelaFretes));

        // Aba de Reservas
        String[] colunasReservas = {"ID", "Pacote", "Destino", "Status", "Data", "Valor Total", "Voucher"};
        modeloReservas = new DefaultTableModel(colunasReservas, 0);
        tabelaReservas = new JTable(modeloReservas);
        tabelaReservas.setRowHeight(25);
        adicionarDadosReservas(modeloReservas);
        abas.addTab("Reservas Turísticas", new JScrollPane(tabelaReservas));

        // Painel de botões
        JPanel panelBotoes = new JPanel();
        panelBotoes.setBackground(Color.WHITE);

        voltarButton = new JButton("Voltar");
        voltarButton.setBackground(new Color(200, 100, 100));
        voltarButton.setForeground(Color.WHITE);

        panelBotoes.add(voltarButton);

        add(panelTop, BorderLayout.NORTH);
        add(abas, BorderLayout.CENTER);
        add(panelBotoes, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void adicionarDadosFretes(DefaultTableModel modelo) {
        modelo.addRow(new Object[]{1, "São Paulo", "Rio de Janeiro", "Entregue", "2025-11-22", "R$ 850,00"});
        modelo.addRow(new Object[]{2, "Campinas", "Brasília", "Em Trânsito", "2025-11-26", "R$ 1800,00"});
        modelo.addRow(new Object[]{3, "Salvador", "Recife", "Confirmada", "2025-12-01", "R$ 950,00"});
    }

    private void adicionarDadosReservas(DefaultTableModel modelo) {
        modelo.addRow(new Object[]{1, "Praia Paradise Cancún", "Cancún", "Confirmada", "2025-12-15", "R$ 9000,00", "VOUCHER-001-75849302"});
        modelo.addRow(new Object[]{2, "Machu Picchu Experience", "Peru", "Confirmada", "2026-01-10", "R$ 20800,00", "VOUCHER-002-94857301"});
        modelo.addRow(new Object[]{3, "Rio de Janeiro 5 Dias", "Rio de Janeiro", "Pendente", "2025-12-20", "R$ 9600,00", "-"});
    }

    public void atualizarFretes(List<OrcamentoFrete> fretes) {
        modeloFretes.setRowCount(0);
        if (fretes == null || fretes.isEmpty()) {
            adicionarDadosFretes(modeloFretes);
            return;
        }
        for (OrcamentoFrete o : fretes) {
            modeloFretes.addRow(new Object[]{o.getId(), o.getOrigem(), o.getDestino(), o.getStatus(), o.getDataExpiracao(), String.format("R$ %.2f", o.getValor())});
        }
    }

    public void atualizarReservas(List<Reserva> reservas) {
        modeloReservas.setRowCount(0);
        if (reservas == null || reservas.isEmpty()) {
            adicionarDadosReservas(modeloReservas);
            return;
        }
        for (Reserva r : reservas) {
            // Reserva holds pacoteTuristicoId - show id and leave destination placeholder
            modeloReservas.addRow(new Object[]{r.getId(), "Pacote #" + r.getPacoteTuristicoId(), "-", r.getStatus(), r.getDataReserva(), String.format("R$ %.2f", r.getValorTotal()), r.getVoucher()});
        }
    }

    public void addDetalhesListener(ActionListener listener) {
        // Detalhes button was removed per request; keep method for compatibility but no-op
    }

    public void addVoltarListener(ActionListener listener) {
        voltarButton.addActionListener(listener);
    }

    public int getLinhaSelecionada() {
        JTable tabelaSelecionada = (abas.getSelectedIndex() == 0) ? tabelaFretes : tabelaReservas;
        return tabelaSelecionada.getSelectedRow();
    }

    public void mostrarDetalhes(String titulo, String detalhes) {
        JOptionPane.showMessageDialog(this, detalhes, titulo, JOptionPane.INFORMATION_MESSAGE);
    }
}
