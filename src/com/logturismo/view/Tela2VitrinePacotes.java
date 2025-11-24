package com.logturismo.view;

import com.logturismo.model.PacoteTuristico;
import java.awt.*;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Consumer;
import javax.swing.*;

public class Tela2VitrinePacotes extends JFrame {
    private JComboBox<String> tipoFilter;
    private JButton filtrarButton, voltarButton;
    private JPanel painelPacotes;
    private JScrollPane scrollPane;
    private java.util.List<PacoteTuristico> pacotes;
    private Consumer<PacoteTuristico> detalhesCallback;
    private Consumer<PacoteTuristico> reservarCallback;

    public Tela2VitrinePacotes(List<PacoteTuristico> pacotes) {
        setTitle("Vitrine de Pacotes Turísticos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);

        // Painel de filtros
        JPanel panelFiltros = new JPanel();
        panelFiltros.setLayout(new GridLayout(1, 3, 10, 10));
        panelFiltros.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelFiltros.setBackground(new Color(70, 130, 180));

        // Removido filtro de destino (manter apenas tipo)
        JLabel labelTipo = new JLabel("Tipo:");
        labelTipo.setForeground(Color.WHITE);
        labelTipo.setFont(new Font("Arial", Font.BOLD, 11));
        tipoFilter = new JComboBox<>(new String[]{"Todos", "LAZER", "AVENTURA", "NEGOCIOS", "CULTURAL"});
        tipoFilter.setBackground(Color.WHITE);

        filtrarButton = new JButton("Filtrar");
        filtrarButton.setBackground(new Color(100, 160, 100));
        filtrarButton.setForeground(Color.WHITE);

        voltarButton = new JButton("Voltar");
        voltarButton.setBackground(new Color(200, 100, 100));
        voltarButton.setForeground(Color.WHITE);

        panelFiltros.add(labelTipo);
        panelFiltros.add(tipoFilter);
        panelFiltros.add(filtrarButton);

        // Painel de pacotes em cards
        painelPacotes = new JPanel();
        painelPacotes.setLayout(new GridLayout(0, 2, 15, 15));
        painelPacotes.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        painelPacotes.setBackground(new Color(240, 240, 240));

        this.pacotes = pacotes;
        adicionarPacotesAoPainel(this.pacotes);

        scrollPane = new JScrollPane(painelPacotes);

        // Painel de rodapé
        JPanel panelRodape = new JPanel();
        panelRodape.setBackground(new Color(70, 130, 180));
        panelRodape.add(voltarButton);

        add(panelFiltros, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panelRodape, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void adicionarPacotesAoPainel(java.util.List<PacoteTuristico> pacotes) {
        painelPacotes.removeAll();
        if (pacotes == null) pacotes = List.of();
        for (PacoteTuristico p : pacotes) {
            painelPacotes.add(criarCardPacote(p));
        }
        painelPacotes.revalidate();
        painelPacotes.repaint();
    }

    private JPanel criarCardPacote(PacoteTuristico pacote) {
        String nome = pacote.getNome();
        String destino = pacote.getDestino();
        String tipo = pacote.getTipo();
        LocalDate inicio = pacote.getDataInicio();
        LocalDate fim = pacote.getDataFim();
        double preco = pacote.getPrecoVenda();
        String descricao = pacote.getDescricao();
        int disponivel = pacote.getLugaresDisponiveis();
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));

        JLabel nomeLbl = new JLabel(nome);
        nomeLbl.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel destinoLbl = new JLabel(destino);
        destinoLbl.setFont(new Font("Arial", Font.PLAIN, 11));

        JLabel tipoLbl = new JLabel(tipo);
        tipoLbl.setFont(new Font("Arial", Font.PLAIN, 11));

        JLabel datasLbl = new JLabel(inicio + " a " + fim);
        datasLbl.setFont(new Font("Arial", Font.PLAIN, 10));

        long dias = java.time.temporal.ChronoUnit.DAYS.between(inicio, fim);
        JLabel duracaoLbl = new JLabel(dias + " dias");
        duracaoLbl.setFont(new Font("Arial", Font.PLAIN, 10));

        JLabel precoLbl = new JLabel("R$ " + String.format("%.2f", preco));
        precoLbl.setFont(new Font("Arial", Font.BOLD, 16));
        precoLbl.setForeground(new Color(0, 128, 0));

        JLabel disponibleLbl = new JLabel("Lugares: " + disponivel);
        disponibleLbl.setFont(new Font("Arial", Font.PLAIN, 10));

        JLabel descricaoLbl = new JLabel(descricao);
        descricaoLbl.setFont(new Font("Arial", Font.ITALIC, 10));

        JButton detalhesButton = new JButton("Ver Detalhes");
        detalhesButton.setBackground(new Color(70, 130, 180));
        detalhesButton.setForeground(Color.WHITE);

        JButton carrinhoButton = new JButton("Reservar");
        carrinhoButton.setBackground(new Color(100, 160, 100));
        carrinhoButton.setForeground(Color.WHITE);

        detalhesButton.addActionListener(e -> {
            if (detalhesCallback != null) detalhesCallback.accept(pacote);
            else JOptionPane.showMessageDialog(this, pacote.getDescricao(), pacote.getNome(), JOptionPane.INFORMATION_MESSAGE);
        });

        carrinhoButton.addActionListener(e -> {
            if (reservarCallback != null) reservarCallback.accept(pacote);
            else {
                String qtd = JOptionPane.showInputDialog(this, "Quantidade:", "1");
                if (qtd != null) JOptionPane.showMessageDialog(this, "Reserva simulada: " + qtd + " lugar(es) para " + pacote.getNome());
            }
        });

        card.add(Box.createVerticalStrut(5));
        card.add(nomeLbl);
        card.add(destinoLbl);
        card.add(tipoLbl);
        card.add(datasLbl);
        card.add(duracaoLbl);
        card.add(descricaoLbl);
        card.add(Box.createVerticalStrut(5));
        card.add(precoLbl);
        card.add(disponibleLbl);
        card.add(Box.createVerticalStrut(5));
        JPanel botoes = new JPanel();
        botoes.setBackground(Color.WHITE);
        botoes.add(detalhesButton);
        botoes.add(Box.createHorizontalStrut(10));
        botoes.add(carrinhoButton);
        card.add(botoes);
        card.add(Box.createVerticalStrut(5));

        return card;
    }

    public void setDetalhesCallback(Consumer<PacoteTuristico> callback) {
        this.detalhesCallback = callback;
    }

    public void setReservarCallback(Consumer<PacoteTuristico> callback) {
        this.reservarCallback = callback;
    }

    public void atualizarPacotes(java.util.List<PacoteTuristico> pacotes) {
        this.pacotes = pacotes;
        adicionarPacotesAoPainel(this.pacotes);
    }

    public void addFiltrarListener(ActionListener listener) {
        filtrarButton.addActionListener(listener);
    }

    public void addVoltarListener(ActionListener listener) {
        voltarButton.addActionListener(listener);
    }

    public String getDestinoFilter() {
        // Destino filter removed; always return "Todos"
        return "Todos";
    }

    public String getTipoFilter() {
        return (String) tipoFilter.getSelectedItem();
    }
}
