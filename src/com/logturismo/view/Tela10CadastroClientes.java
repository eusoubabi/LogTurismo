package com.logturismo.view;

import com.logturismo.model.Usuario;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Tela10CadastroClientes extends JFrame {
    private JTextField nomeField, emailField, cpfField, telefoneField, enderecoField;
    private JButton adicionarButton, editarButton, excluirButton, voltarButton;
    private JTable clientesTable;
    private DefaultTableModel tableModel;

    public Tela10CadastroClientes(List<Usuario> clientes) {
        setTitle("Cadastro de Clientes");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 650);
        setLocationRelativeTo(null);

        // Painel de formulário
        JPanel panelForm = new JPanel();
        panelForm.setLayout(new GridLayout(3, 5, 10, 10));
        panelForm.setBorder(BorderFactory.createTitledBorder("Novo Cliente"));
        panelForm.setBackground(Color.WHITE);

        panelForm.add(new JLabel("Nome:"));
        nomeField = new JTextField();
        panelForm.add(nomeField);

        panelForm.add(new JLabel("Email:"));
        emailField = new JTextField();
        panelForm.add(emailField);

        panelForm.add(new JLabel("CPF:"));
        cpfField = new JTextField();
        panelForm.add(cpfField);

        panelForm.add(new JLabel("Telefone:"));
        telefoneField = new JTextField();
        panelForm.add(telefoneField);

        panelForm.add(new JLabel("Endereço:"));
        enderecoField = new JTextField();
        panelForm.add(enderecoField);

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

        // Tabela de clientes
        String[] colunas = {"ID", "Nome", "Email", "CPF", "Telefone", "Endereço", "Status"};
        tableModel = new DefaultTableModel(colunas, 0);
        clientesTable = new JTable(tableModel);
        clientesTable.setRowHeight(25);
        atualizarTabela(clientes);

        JScrollPane scrollPane = new JScrollPane(clientesTable);

        add(panelForm, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    private void atualizarTabela(List<Usuario> clientes) {
        tableModel.setRowCount(0);
        for (Usuario c : clientes) {
            if (c.getTipo().equals("CLIENTE")) {
                tableModel.addRow(new Object[]{
                    c.getId(), c.getNome(), c.getEmail(), c.getCpf(),
                    c.getTelefone(), c.getEndereco(), c.isAtivo() ? "Ativo" : "Inativo"
                });
            }
        }
    }

    public String getNome() { return nomeField.getText(); }
    public String getEmail() { return emailField.getText(); }
    public String getCpf() { return cpfField.getText(); }
    public String getTelefone() { return telefoneField.getText(); }
    public String getEndereco() { return enderecoField.getText(); }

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

    public void limparCampos() {
        nomeField.setText("");
        emailField.setText("");
        cpfField.setText("");
        telefoneField.setText("");
        enderecoField.setText("");
    }

    public void mostrarMensagem(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }
}
