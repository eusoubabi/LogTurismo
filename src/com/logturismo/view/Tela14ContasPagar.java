package com.logturismo.view;

import com.logturismo.model.ContaPagar;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Tela14ContasPagar extends JFrame {
    private JComboBox<String> filtroStatus;
    private JButton pagarButton, registrarPagButton, filtrarButton, voltarButton;
    private JTable contasTable;
    private DefaultTableModel tableModel;
    private JLabel totalPendentLabel, totalVencidoLabel;

    public Tela14ContasPagar(List<ContaPagar> contas) {
        setTitle("Gestão de Contas a Pagar");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1150, 700);
        setLocationRelativeTo(null);

        // Painel superior com resumo
        JPanel panelResumo = new JPanel();
        panelResumo.setLayout(new GridLayout(1, 3, 20, 10));
        panelResumo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelResumo.setBackground(new Color(240, 240, 240));

        JPanel cardTotal = criarCardResumo("Total a Pagar", "R$ 45.600,00", new Color(200, 100, 100));
        JPanel cardPendente = criarCardResumo("Pendente", "R$ 28.300,00", new Color(255, 165, 0));
        totalPendentLabel = (JLabel) cardPendente.getComponent(1);

        JPanel cardVencido = criarCardResumo("Vencido", "R$ 12.500,00", new Color(200, 50, 50));
        totalVencidoLabel = (JLabel) cardVencido.getComponent(1);

        panelResumo.add(cardTotal);
        panelResumo.add(cardPendente);
        panelResumo.add(cardVencido);

        // Painel de filtros
        JPanel panelFiltros = new JPanel();
        panelFiltros.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));
        panelFiltros.setBackground(new Color(70, 130, 180));

        JLabel labelFiltro = new JLabel("Status:");
        labelFiltro.setForeground(Color.WHITE);
        labelFiltro.setFont(new Font("Arial", Font.BOLD, 11));
        filtroStatus = new JComboBox<>(new String[]{"Todos", "PENDENTE", "PARCIAL", "PAGO"});
        filtroStatus.setBackground(Color.WHITE);

        filtrarButton = new JButton("Filtrar");
        filtrarButton.setBackground(new Color(100, 160, 100));
        filtrarButton.setForeground(Color.WHITE);

        panelFiltros.add(labelFiltro);
        panelFiltros.add(filtroStatus);
        panelFiltros.add(filtrarButton);

        // Tabela de contas
        String[] colunas = {"ID", "Parceiro", "Tipo Serviço", "Valor Total", "Valor Pago", "Saldo", "Vencimento", "Status", "Dias Vencido"};
        tableModel = new DefaultTableModel(colunas, 0);
        contasTable = new JTable(tableModel);
        contasTable.setRowHeight(25);
        contasTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        atualizarTabela(contas);

        JScrollPane scrollPane = new JScrollPane(contasTable);

        // Painel de botões
        JPanel panelBotoes = new JPanel();
        panelBotoes.setBackground(Color.WHITE);
        panelBotoes.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        pagarButton = new JButton("Registrar Pagamento");
        pagarButton.setBackground(new Color(100, 160, 100));
        pagarButton.setForeground(Color.WHITE);

        registrarPagButton = new JButton("Pagamento Parcial");
        registrarPagButton.setBackground(new Color(70, 130, 180));
        registrarPagButton.setForeground(Color.WHITE);

        voltarButton = new JButton("Voltar");
        voltarButton.setBackground(new Color(200, 100, 100));
        voltarButton.setForeground(Color.WHITE);

        panelBotoes.add(pagarButton);
        panelBotoes.add(registrarPagButton);
        panelBotoes.add(voltarButton);

        add(panelResumo, BorderLayout.NORTH);
        add(panelFiltros, BorderLayout.PAGE_START);
        add(scrollPane, BorderLayout.CENTER);
        add(panelBotoes, BorderLayout.SOUTH);

        setVisible(true);
    }

    private JPanel criarCardResumo(String titulo, String valor, Color cor) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(cor);
        card.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel tituloLabel = new JLabel(titulo);
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 12));
        tituloLabel.setForeground(Color.WHITE);
        tituloLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel valorLabel = new JLabel(valor);
        valorLabel.setFont(new Font("Arial", Font.BOLD, 20));
        valorLabel.setForeground(Color.WHITE);
        valorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(Box.createVerticalStrut(5));
        card.add(tituloLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(valorLabel);
        card.add(Box.createVerticalStrut(5));

        return card;
    }

    private void atualizarTabela(List<ContaPagar> contas) {
        tableModel.setRowCount(0);
        
        // Dados mockados realistas
        Object[][] dadosMock = {
            {1, "Hotel Cancún Paradise", "Hospedagem", "R$ 8.500,00", "R$ 8.500,00", "R$ 0,00", "2025-11-15", "PAGO", "-"},
            {2, "Aéreo Latam", "Passagens Aéreas", "R$ 12.000,00", "R$ 6.000,00", "R$ 6.000,00", "2025-12-10", "PARCIAL", "-"},
            {3, "Receptivo Peru", "Passeios Locais", "R$ 4.200,00", "R$ 0,00", "R$ 4.200,00", "2025-11-20", "PENDENTE", "32 dias"},
            {4, "Transportadora XYZ", "Frete Logística", "R$ 3.600,00", "R$ 0,00", "R$ 3.600,00", "2025-11-15", "PENDENTE", "32 dias"}
        };
        
        for (Object[] row : dadosMock) {
            tableModel.addRow(row);
        }
        
        // Adicionar dados da lista se existirem
        for (ContaPagar c : contas) {
            long diasVencido = c.estaVencida() ? java.time.temporal.ChronoUnit.DAYS.between(c.getDataVencimento(), java.time.LocalDate.now()) : 0;
            tableModel.addRow(new Object[]{
                c.getId(), "Parceiro " + c.getParceiroId(), c.getTipoServico(),
                String.format("R$ %.2f", c.getValorTotal()),
                String.format("R$ %.2f", c.getValorPago()),
                String.format("R$ %.2f", c.getSaldoPendente()),
                c.getDataVencimento(),
                c.getStatus(),
                c.estaVencida() ? diasVencido + " dias" : "-"
            });
        }
    }

    public void addPagarListener(ActionListener listener) {
        pagarButton.addActionListener(listener);
    }

    public void addRegistrarPagParcialListener(ActionListener listener) {
        registrarPagButton.addActionListener(listener);
    }

    public void addFiltrarListener(ActionListener listener) {
        filtrarButton.addActionListener(listener);
    }

    public void addVoltarListener(ActionListener listener) {
        voltarButton.addActionListener(listener);
    }

    public String getStatusFiltro() {
        return (String) filtroStatus.getSelectedItem();
    }

    public int getLinhaSelecionada() {
        return contasTable.getSelectedRow();
    }

    public void mostrarMensagem(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }
}
