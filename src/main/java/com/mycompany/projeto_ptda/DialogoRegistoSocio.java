package com.mycompany.projeto_ptda;

import javax.swing.*;
import java.awt.*;

public class DialogoRegistoSocio extends JDialog {
    private JTextField txtNome = new JTextField(20);
    private JTextField txtEmail = new JTextField(20);
    private JPasswordField txtPass = new JPasswordField(20);
    private JTextField txtNumSocio = new JTextField(10);
    private JTextField txtContacto = new JTextField(15);
    private boolean confirmado = false;

    public DialogoRegistoSocio(Frame parent) {
        super(parent, "Registar Novo Sócio", true); // true torna-o modal
        setLayout(new BorderLayout());

        JPanel painelCampos = new JPanel(new GridLayout(5, 2, 10, 10));
        painelCampos.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        painelCampos.add(new JLabel("Nome:")); painelCampos.add(txtNome);
        painelCampos.add(new JLabel("Email:")); painelCampos.add(txtEmail);
        painelCampos.add(new JLabel("Password:")); painelCampos.add(txtPass);
        painelCampos.add(new JLabel("Nº Sócio:")); painelCampos.add(txtNumSocio);
        painelCampos.add(new JLabel("Contacto:")); painelCampos.add(txtContacto);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBackground(new Color(0, 102, 51));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.addActionListener(e -> {
            if (txtNome.getText().isEmpty() || txtEmail.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nome e Email são obrigatórios!");
            } else {
                confirmado = true;
                setVisible(false);
            }
        });

        add(painelCampos, BorderLayout.CENTER);
        add(btnGuardar, BorderLayout.SOUTH);
        
        pack();
        setLocationRelativeTo(parent);
    }

    // Getters para extrair os dados depois
    public Socio getSocio() {
        if (!confirmado) return null;
        Socio s = new Socio();
        s.setNome(txtNome.getText());
        s.setEmail(txtEmail.getText());
        s.setPasswordHash(new String(txtPass.getPassword()));
        s.setNumeroSocio(Integer.parseInt(txtNumSocio.getText()));
        s.setContacto(txtContacto.getText());
        s.setTipoUtilizador("SOCIO");
        return s;
    }
}