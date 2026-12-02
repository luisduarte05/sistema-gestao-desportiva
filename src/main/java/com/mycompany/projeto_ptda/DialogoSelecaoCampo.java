package com.mycompany.projeto_ptda;

import java.awt.*;
import java.util.List;
import javax.swing.*;


class CampoRenderer extends DefaultListCellRenderer {
    @Override
    public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
        JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
        Campo campo = (Campo) value;

        // Estilo do texto: Nome [ESTADO]
        String corEstado = campo.getEstado().equalsIgnoreCase("DISPONIVEL") ? "#009933" : "#CC0000";
        label.setText("<html><div style='padding: 5px;'>"
                + "<b>" + campo.getNome() + "</b><br/>"
                + "<span style='color: " + corEstado + "; font-size: 10px;'>" + campo.getEstado().toUpperCase() + "</span>"
                + "</div></html>");

        // Espaçamento e cores de seleção
        label.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
        if (isSelected) {
            label.setBackground(new Color(230, 245, 255));
            label.setForeground(Color.BLACK);
        }
        return label;
    }
}


public class DialogoSelecaoCampo extends JDialog {
    private Campo campoSelecionado = null;

    public DialogoSelecaoCampo(Frame pai, String tipo, List<Campo> campos) {
        super(pai, "Escolha o Campo: " + tipo, true);
        
        // Configurações de Design
        setUndecorated(false); // Manter a barra mas podes usar true para estilo personalizado
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        // Header
        JLabel lblTitulo = new JLabel("Selecione um " + tipo, SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        add(lblTitulo, BorderLayout.NORTH);

        // Lista
        DefaultListModel<Campo> model = new DefaultListModel<>();
        for (Campo c : campos) model.addElement(c);
        
        JList<Campo> listaUI = new JList<>(model);
        listaUI.setCellRenderer(new CampoRenderer());
        listaUI.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listaUI.setFixedCellHeight(55); // Altura de cada "Card"

        // Evento de Clique (Seleciona e fecha logo)
        listaUI.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                campoSelecionado = listaUI.getSelectedValue();
                dispose();
            }
        });

        JScrollPane scroll = new JScrollPane(listaUI);
        scroll.setBorder(null);
        add(scroll, BorderLayout.CENTER);

        // Finalização
        setSize(350, 450);
        setLocationRelativeTo(pai);
    }

    public Campo getCampoSelecionado() { return campoSelecionado; }
}