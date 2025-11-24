package com.logturismo.view;

import java.awt.*;
import java.awt.event.ActionListener;
import javax.swing.*;

public class Tela7Roteirizacao extends JFrame {
    private JPanel mapPanel;
    private JButton gerarRotaButton, imprimirButton, voltarButton;
    private JTextArea rotasTextArea;

    public Tela7Roteirizacao() {
        setTitle("Roteirização e Alocação de Viagens");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);

        // Painel de controles
        JPanel panelControles = new JPanel();
        panelControles.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panelControles.setBackground(new Color(70, 130, 180));

        JLabel titulo = new JLabel("Planejamento de Rotas Otimizadas");
        titulo.setFont(new Font("Arial", Font.BOLD, 14));
        titulo.setForeground(Color.WHITE);

        gerarRotaButton = new JButton("Gerar Rota Otimizada");
        gerarRotaButton.setBackground(new Color(100, 160, 100));
        gerarRotaButton.setForeground(Color.WHITE);

        imprimirButton = new JButton("Imprimir");
        imprimirButton.setBackground(new Color(70, 130, 180));
        imprimirButton.setForeground(Color.WHITE);

        voltarButton = new JButton("Voltar");
        voltarButton.setBackground(new Color(200, 100, 100));
        voltarButton.setForeground(Color.WHITE);

        panelControles.add(titulo);
        panelControles.add(Box.createHorizontalStrut(50));
        panelControles.add(gerarRotaButton);
        panelControles.add(imprimirButton);
        panelControles.add(voltarButton);

        // Painel de mapa (simulado)
        mapPanel = new JPanel();
        mapPanel.setBackground(new Color(220, 240, 220));
        mapPanel.setBorder(BorderFactory.createTitledBorder("Mapa de Rotas"));

        // Painel de texto com detalhes
        rotasTextArea = new JTextArea();
        rotasTextArea.setText("Rotas Otimizadas:\n\n" +
                "Rota 1: São Paulo → Campinas → Jundiaí\n" +
                "Veículo: ABC1234\n" +
                "Motorista: Carlos\n" +
                "Distância: 89 km\n" +
                "Tempo Estimado: 2h 30min\n\n" +
                "Rota 2: Sorocaba → Itu → Salto\n" +
                "Veículo: XYZ9876\n" +
                "Motorista: João\n" +
                "Distância: 56 km\n" +
                "Tempo Estimado: 1h 45min");
        rotasTextArea.setEditable(false);
        rotasTextArea.setFont(new Font("Courier New", Font.PLAIN, 11));

        JScrollPane scrollPane = new JScrollPane(rotasTextArea);

        add(panelControles, BorderLayout.NORTH);
        add(mapPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void addGerarRotaListener(ActionListener listener) {
        gerarRotaButton.addActionListener(listener);
    }

    public void addImprimirListener(ActionListener listener) {
        imprimirButton.addActionListener(listener);
    }

    public void addVoltarListener(ActionListener listener) {
        voltarButton.addActionListener(listener);
    }

    public void mostrarMensagem(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }
}
