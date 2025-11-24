package com.logturismo.view;

import com.logturismo.model.Veiculo;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Tela4CadastroVeiculos extends JFrame {
    private JTextField placaField, modeloField, marcaField, anoField, capacidadeField, custoField;
    private JTextField quilometragemField;
    private JComboBox<String> tipoCombo, statusCombo;
    private JButton adicionarButton, editarButton, excluirButton, voltarButton;
    private JTable veiculosTable;
    private DefaultTableModel tableModel;

    public Tela4CadastroVeiculos(List<Veiculo> veiculos) {
        setTitle("Cadastro de Veículos e Frotas");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1000, 650);
        setLocationRelativeTo(null);

        // Painel de formulário
        JPanel panelForm = new JPanel();
        panelForm.setLayout(new GridLayout(5, 4, 10, 10));
        panelForm.setBorder(BorderFactory.createTitledBorder("Novo Veículo"));
        panelForm.setBackground(Color.WHITE);

        panelForm.add(new JLabel("Placa:"));
        placaField = new JTextField();
        panelForm.add(placaField);

        panelForm.add(new JLabel("Modelo:"));
        modeloField = new JTextField();
        panelForm.add(modeloField);

        panelForm.add(new JLabel("Marca:"));
        marcaField = new JTextField();
        panelForm.add(marcaField);

        panelForm.add(new JLabel("Ano:"));
        anoField = new JTextField();
        panelForm.add(anoField);

        panelForm.add(new JLabel("Tipo:"));
        tipoCombo = new JComboBox<>(new String[]{"CARRO", "CAMINHAO", "MOTO"});
        panelForm.add(tipoCombo);

        panelForm.add(new JLabel("Capacidade (kg):"));
        capacidadeField = new JTextField();
        panelForm.add(capacidadeField);

        panelForm.add(new JLabel("Custo:"));
        custoField = new JTextField();
        panelForm.add(custoField);

        panelForm.add(new JLabel("Quilometragem:"));
        quilometragemField = new JTextField();
        panelForm.add(quilometragemField);

        panelForm.add(new JLabel("Status:"));
        statusCombo = new JComboBox<>(new String[]{"ATIVO", "INATIVO", "MANUTENCAO"});
        panelForm.add(statusCombo);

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

        // Tabela de veículos
        String[] colunas = {"ID", "Placa", "Modelo", "Marca", "Ano", "Tipo", "Capacidade (kg)", "Status", "Quilometragem"};
        tableModel = new DefaultTableModel(colunas, 0);
        veiculosTable = new JTable(tableModel);
        veiculosTable.setRowHeight(25);
        atualizarTabela(veiculos);

        JScrollPane scrollPane = new JScrollPane(veiculosTable);

        add(panelForm, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    public void atualizarTabela(List<Veiculo> veiculos) {
        tableModel.setRowCount(0);
        for (Veiculo v : veiculos) {
            tableModel.addRow(new Object[]{
                v.getId(), v.getPlaca(), v.getModelo(), v.getMarca(), v.getAno(),
                v.getTipoVeiculo(), v.getCapacidadePeso(), v.getStatus(), v.getQuilometragem()
            });
        }
    }

    public int getLinhaSelecionada() {
        return veiculosTable.getSelectedRow();
    }

    public String getPlaca() { return placaField.getText(); }
    public String getModelo() { return modeloField.getText(); }
    public String getMarca() { return marcaField.getText(); }
    public int getAno() {
        try { return Integer.parseInt(anoField.getText().trim()); } catch (Exception e) { return 0; }
    }
    public String getTipo() { return (String) tipoCombo.getSelectedItem(); }
    public double getCapacidade() { try { return Double.parseDouble(capacidadeField.getText().trim()); } catch (Exception e) { return 0.0; } }
    public double getCusto() { try { return Double.parseDouble(custoField.getText().trim()); } catch (Exception e) { return 0.0; } }
    public double getQuilometragem() { try { return Double.parseDouble(quilometragemField.getText().trim()); } catch (Exception e) { return 0.0; } }
    public String getStatus() { return (String) statusCombo.getSelectedItem(); }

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
        placaField.setText("");
        modeloField.setText("");
        marcaField.setText("");
        anoField.setText("");
        capacidadeField.setText("");
        custoField.setText("");
        quilometragemField.setText("");
    }

    public void mostrarMensagem(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }
}
