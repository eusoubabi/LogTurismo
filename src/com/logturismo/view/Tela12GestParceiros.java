package com.logturismo.view;

import com.logturismo.model.Parceiro;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class Tela12GestParceiros extends JFrame {
    private JTextField nomeField, emailField, cnpjField, telefoneField, comissaoField;
    private JComboBox<String> tipoCombo;
    private JButton adicionarButton, editarButton, excluirButton, voltarButton;
    private JTable parceiroTable;
    private DefaultTableModel tableModel;

    public Tela12GestParceiros(List<Parceiro> parceiros) {
        setTitle("Cadastro e Gestão de Parceiros/Fornecedores");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 650);
        setLocationRelativeTo(null);

        // Painel de formulário
        JPanel panelForm = new JPanel();
        panelForm.setLayout(new GridLayout(3, 5, 10, 10));
        panelForm.setBorder(BorderFactory.createTitledBorder("Novo Parceiro"));
        panelForm.setBackground(Color.WHITE);

        panelForm.add(new JLabel("Nome:"));
        nomeField = new JTextField();
        panelForm.add(nomeField);

        panelForm.add(new JLabel("Tipo:"));
        tipoCombo = new JComboBox<>(new String[]{"HOTEL", "AEREA", "RECEPTIVO", "OUTRO"});
        panelForm.add(tipoCombo);

        panelForm.add(new JLabel("CNPJ:"));
        cnpjField = new JTextField();
        panelForm.add(cnpjField);

        panelForm.add(new JLabel("Email:"));
        emailField = new JTextField();
        panelForm.add(emailField);

        panelForm.add(new JLabel("Telefone:"));
        telefoneField = new JTextField();
        panelForm.add(telefoneField);

        panelForm.add(new JLabel("Comissão (%):"));
        comissaoField = new JTextField();
        panelForm.add(comissaoField);

        // Painel de botões
        JPanel panelBotoes = new JPanel();
        panelBotoes.setBackground(Color.WHITE);

        adicionarButton = new JButton("Adicionar");
        adicionarButton.setBackground(new Color(100, 160, 100));
        adicionarButton.setForeground(Color.WHITE);

        editarButton = new JButton("Editar");
        editarButton.setBackground(new Color(70, 130, 180));
        editarButton.setForeground(Color.WHITE);

        excluirButton = new JButton("Excluir");
        excluirButton.setBackground(new Color(200, 100, 100));
        excluirButton.setForeground(Color.WHITE);

        voltarButton = new JButton("Voltar");
        voltarButton.setBackground(new Color(150, 150, 150));
        voltarButton.setForeground(Color.WHITE);

        panelBotoes.add(adicionarButton);
        panelBotoes.add(editarButton);
        panelBotoes.add(excluirButton);
        panelBotoes.add(voltarButton);
        panelForm.add(panelBotoes);

        // Tabela de parceiros
        String[] colunas = {"ID", "Nome", "Tipo", "CNPJ", "Email", "Telefone", "Comissão", "Status"};
        tableModel = new DefaultTableModel(colunas, 0);
        parceiroTable = new JTable(tableModel);
        parceiroTable.setRowHeight(25);
        atualizarTabela(parceiros);

        JScrollPane scrollPane = new JScrollPane(parceiroTable);

        add(panelForm, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    private void atualizarTabela(List<Parceiro> parceiros) {
        tableModel.setRowCount(0);
        for (Parceiro p : parceiros) {
            tableModel.addRow(new Object[]{
                p.getId(), p.getNome(), p.getTipo(), p.getCnpj(),
                p.getEmail(), p.getTelefone(), String.format("%.1f%%", p.getComissao()),
                p.getStatus()
            });
        }
    }

    public String getNome() { return nomeField.getText(); }
    public String getTipo() { return (String) tipoCombo.getSelectedItem(); }
    public String getCnpj() { return cnpjField.getText(); }
    public String getEmail() { return emailField.getText(); }
    public String getTelefone() { return telefoneField.getText(); }
    public double getComissao() { return Double.parseDouble(comissaoField.getText()); }

    public void addAdicionarListener(ActionListener listener) {
        adicionarButton.addActionListener(listener);
    }

    public void addEditarListener(ActionListener listener) {
        editarButton.addActionListener(listener);
    }

    public void addExcluirListener(ActionListener listener) {
        excluirButton.addActionListener(listener);
    }

    public void addVoltarListener(ActionListener listener) {
        voltarButton.addActionListener(listener);
    }

    public void mostrarMensagem(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }
}
