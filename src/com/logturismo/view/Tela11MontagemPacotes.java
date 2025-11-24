package com.logturismo.view;

import com.logturismo.model.PacoteTuristico;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.List;

public class Tela11MontagemPacotes extends JFrame {
    private JTextField nomeField, destinoField, dataInicioField, dataFimField, precoCustoField, precoVendaField;
    private JComboBox<String> tipoCombo;
    private JButton adicionarButton, editarButton, calcularMargemButton, voltarButton;
    private JTable pacotesTable;
    private DefaultTableModel tableModel;
    private JLabel margemLabel;

    public Tela11MontagemPacotes(List<PacoteTuristico> pacotes) {
        setTitle("Cadastro e Montagem de Pacotes Turísticos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);

        // Painel de formulário
        JPanel panelForm = new JPanel();
        panelForm.setLayout(new GridLayout(4, 4, 10, 10));
        panelForm.setBorder(BorderFactory.createTitledBorder("Novo Pacote Turístico"));
        panelForm.setBackground(Color.WHITE);

        panelForm.add(new JLabel("Nome do Pacote:"));
        nomeField = new JTextField();
        panelForm.add(nomeField);

        panelForm.add(new JLabel("Destino:"));
        destinoField = new JTextField();
        panelForm.add(destinoField);

        panelForm.add(new JLabel("Tipo:"));
        tipoCombo = new JComboBox<>(new String[]{"LAZER", "AVENTURA", "NEGOCIOS", "CULTURAL"});
        panelForm.add(tipoCombo);

        panelForm.add(new JLabel("Data Início:"));
        dataInicioField = new JTextField("yyyy-MM-dd");
        panelForm.add(dataInicioField);

        panelForm.add(new JLabel("Data Fim:"));
        dataFimField = new JTextField("yyyy-MM-dd");
        panelForm.add(dataFimField);

        panelForm.add(new JLabel("Preço de Custo:"));
        precoCustoField = new JTextField();
        panelForm.add(precoCustoField);

        panelForm.add(new JLabel("Preço de Venda:"));
        precoVendaField = new JTextField();
        panelForm.add(precoVendaField);

        panelForm.add(new JLabel("Margem de Lucro:"));
        margemLabel = new JLabel("0%");
        margemLabel.setFont(new Font("Arial", Font.BOLD, 12));
        margemLabel.setForeground(new Color(0, 128, 0));
        panelForm.add(margemLabel);

        // Painel de botões
        JPanel panelBotoes = new JPanel();
        panelBotoes.setBackground(Color.WHITE);

        calcularMargemButton = new JButton("Calcular Margem");
        calcularMargemButton.setBackground(new Color(70, 130, 180));
        calcularMargemButton.setForeground(Color.WHITE);

        adicionarButton = new JButton("Adicionar");
        adicionarButton.setBackground(new Color(100, 160, 100));
        adicionarButton.setForeground(Color.WHITE);

        editarButton = new JButton("Editar");
        editarButton.setBackground(new Color(160, 100, 160));
        editarButton.setForeground(Color.WHITE);

        voltarButton = new JButton("Voltar");
        voltarButton.setBackground(new Color(200, 100, 100));
        voltarButton.setForeground(Color.WHITE);

        panelBotoes.add(calcularMargemButton);
        panelBotoes.add(adicionarButton);
        panelBotoes.add(editarButton);
        panelBotoes.add(voltarButton);
        panelForm.add(panelBotoes);

        // Tabela de pacotes
        String[] colunas = {"ID", "Nome", "Destino", "Tipo", "Início", "Fim", "Custo", "Venda", "Margem %", "Lugares"};
        tableModel = new DefaultTableModel(colunas, 0);
        pacotesTable = new JTable(tableModel);
        pacotesTable.setRowHeight(25);
        atualizarTabela(pacotes);

        JScrollPane scrollPane = new JScrollPane(pacotesTable);

        add(panelForm, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    private void atualizarTabela(List<PacoteTuristico> pacotes) {
        tableModel.setRowCount(0);
        
        // Dados mockados com valores realistas
        Object[][] dadosMock = {
            {1, "Praia Paradise Cancún", "Cancún", "LAZER", "2025-12-15", "2025-12-22", "R$ 1800,00", "R$ 4500,00", "60,0%", 42},
            {2, "Machu Picchu Experience", "Peru", "AVENTURA", "2026-01-10", "2026-01-15", "R$ 3500,00", "R$ 5200,00", "32,7%", 13},
            {3, "Rio de Janeiro 5 Dias", "Rio de Janeiro", "LAZER", "2025-12-20", "2025-12-25", "R$ 1800,00", "R$ 3200,00", "43,8%", 35},
            {4, "Conferência Empresarial", "São Paulo", "NEGOCIOS", "2026-02-01", "2026-02-04", "R$ 1200,00", "R$ 1800,00", "33,3%", 65}
        };
        
        for (Object[] row : dadosMock) {
            tableModel.addRow(row);
        }
        
        // Adicionar dados da lista se existirem
        for (PacoteTuristico p : pacotes) {
            tableModel.addRow(new Object[]{
                p.getId(), p.getNome(), p.getDestino(), p.getTipo(),
                p.getDataInicio(), p.getDataFim(),
                String.format("R$ %.2f", p.getPrecoCusto()),
                String.format("R$ %.2f", p.getPrecoVenda()),
                String.format("%.1f%%", p.getMargemLucro()),
                p.getLugaresDisponiveis()
            });
        }
    }

    public void addCalcularMargemListener(ActionListener listener) {
        calcularMargemButton.addActionListener(listener);
    }

    public void addAdicionarListener(ActionListener listener) {
        adicionarButton.addActionListener(listener);
    }

    public void addEditarListener(ActionListener listener) {
        editarButton.addActionListener(listener);
    }

    public void addVoltarListener(ActionListener listener) {
        voltarButton.addActionListener(listener);
    }

    public String getNomePacote() { return nomeField.getText(); }
    public String getDestino() { return destinoField.getText(); }
    public String getTipo() { return (String) tipoCombo.getSelectedItem(); }
    public String getDataInicio() { return dataInicioField.getText(); }
    public String getDataFim() { return dataFimField.getText(); }
    public double getPrecoCusto() { return Double.parseDouble(precoCustoField.getText()); }
    public double getPrecoVenda() { return Double.parseDouble(precoVendaField.getText()); }

    public void atualizarMargem(double margem) {
        margemLabel.setText(String.format("%.1f%%", margem));
        if (margem >= 20) {
            margemLabel.setForeground(new Color(0, 128, 0));
        } else if (margem >= 10) {
            margemLabel.setForeground(new Color(255, 165, 0));
        } else {
            margemLabel.setForeground(new Color(255, 0, 0));
        }
    }

    public void mostrarMensagem(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }
}
