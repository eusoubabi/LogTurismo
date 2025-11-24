package com.logturismo.view;

import com.logturismo.model.Insumo;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Tela5EstoqueInsumos extends JFrame {
    private JTextField nomeField, quantidadeField, pontoMinimoField, valorField;
    private JComboBox<String> tipoCombo, unidadeCombo;
    private JButton adicionarButton, atualizarButton, excluirButton, voltarButton;
    private JTable estoqueTable;
    private DefaultTableModel tableModel;

    public Tela5EstoqueInsumos(List<Insumo> insumos) {
        setTitle("Controle de Estoque e Insumos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 650);
        setLocationRelativeTo(null);

        // Painel de formulário
        JPanel panelForm = new JPanel();
        panelForm.setLayout(new GridLayout(4, 4, 10, 10));
        panelForm.setBorder(BorderFactory.createTitledBorder("Novo Insumo"));
        panelForm.setBackground(Color.WHITE);

        panelForm.add(new JLabel("Nome:"));
        nomeField = new JTextField();
        panelForm.add(nomeField);

        panelForm.add(new JLabel("Tipo:"));
        tipoCombo = new JComboBox<>(new String[]{"PNEU", "OLEO", "COMBUSTIVEL", "PECA", "OUTRO"});
        panelForm.add(tipoCombo);

        panelForm.add(new JLabel("Unidade:"));
        unidadeCombo = new JComboBox<>(new String[]{"UN", "L", "KG"});
        panelForm.add(unidadeCombo);

        panelForm.add(new JLabel("Quantidade:"));
        quantidadeField = new JTextField();
        panelForm.add(quantidadeField);

        panelForm.add(new JLabel("Ponto Mínimo:"));
        pontoMinimoField = new JTextField();
        panelForm.add(pontoMinimoField);

        panelForm.add(new JLabel("Valor Unitário:"));
        valorField = new JTextField();
        panelForm.add(valorField);

        // Painel de botões
        JPanel panelBotoes = new JPanel();
        panelBotoes.setBackground(Color.WHITE);
        adicionarButton = new JButton("Adicionar");
        adicionarButton.setBackground(new Color(100, 160, 100));
        adicionarButton.setForeground(Color.WHITE);

        atualizarButton = new JButton("Atualizar Estoque");
        atualizarButton.setBackground(new Color(70, 130, 180));
        atualizarButton.setForeground(Color.WHITE);

        excluirButton = new JButton("Excluir");
        excluirButton.setBackground(new Color(200, 100, 100));
        excluirButton.setForeground(Color.WHITE);

        voltarButton = new JButton("Voltar");
        voltarButton.setBackground(new Color(150, 150, 150));
        voltarButton.setForeground(Color.WHITE);

        panelBotoes.add(adicionarButton);
        panelBotoes.add(atualizarButton);
        panelBotoes.add(excluirButton);
        panelBotoes.add(voltarButton);
        panelForm.add(panelBotoes);

        // Tabela de estoque
        String[] colunas = {"ID", "Nome", "Tipo", "Quantidade", "Unidade", "Ponto Mínimo", "Valor Unit.", "Alerta"};
        tableModel = new DefaultTableModel(colunas, 0);
        estoqueTable = new JTable(tableModel);
        estoqueTable.setRowHeight(25);
        atualizarTabela(insumos);

        JScrollPane scrollPane = new JScrollPane(estoqueTable);

        add(panelForm, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    public void atualizarTabela(List<Insumo> insumos) {
        tableModel.setRowCount(0);
        for (Insumo i : insumos) {
            String alerta = i.precisaPedido() ? "⚠️ BAIXO" : "✓ OK";
            tableModel.addRow(new Object[]{
                i.getId(), i.getNome(), i.getTipo(), i.getQuantidade(),
                i.getUnidade(), i.getPontoMinimo(),
                String.format("R$ %.2f", i.getValorUnitario()), alerta
            });
        }
    }

    public int getLinhaSelecionada() {
        return estoqueTable.getSelectedRow();
    }

    public String getNome() { return nomeField.getText(); }
    public String getTipo() { return (String) tipoCombo.getSelectedItem(); }
    public String getUnidade() { return (String) unidadeCombo.getSelectedItem(); }
    public int getQuantidade() { try { return Integer.parseInt(quantidadeField.getText().trim()); } catch (Exception e) { return 0; } }
    public int getPontoMinimo() { try { return Integer.parseInt(pontoMinimoField.getText().trim()); } catch (Exception e) { return 0; } }
    public double getValor() { try { return Double.parseDouble(valorField.getText().trim()); } catch (Exception e) { return 0.0; } }

    public void limparCampos() {
        nomeField.setText("");
        quantidadeField.setText("");
        pontoMinimoField.setText("");
        valorField.setText("");
        tipoCombo.setSelectedIndex(0);
        unidadeCombo.setSelectedIndex(0);
    }

    public void addAdicionarListener(ActionListener listener) {
        adicionarButton.addActionListener(listener);
    }

    public void addAtualizarListener(ActionListener listener) {
        atualizarButton.addActionListener(listener);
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
