package com.mycompany.projeto_ptda;

import javax.swing.JFrame;
import java.awt.Dimension;
import java.awt.Toolkit;

/**
 * Classe utilitária para padronizar o comportamento das janelas da aplicação.
 * Centraliza janelas e define tamanho consistente.
 */
public class WindowUtils {

    // Dimensões padrão para as janelas
    private static final int LARGURA_PADRAO = 1000;
    private static final int ALTURA_PADRAO = 700;

    /**
     * Centraliza uma janela na tela e define o tamanho padrão.
     * 
     * @param frame A janela a ser centralizada
     */
    public static void centralizarERedimensionar(JFrame frame) {
        // Define tamanho padrão
        frame.setSize(LARGURA_PADRAO, ALTURA_PADRAO);

        // Centraliza na tela
        frame.setLocationRelativeTo(null);
    }

    /**
     * Centraliza uma janela na tela com tamanho personalizado.
     * 
     * @param frame   A janela a ser centralizada
     * @param largura Largura desejada
     * @param altura  Altura desejada
     */
    public static void centralizarERedimensionar(JFrame frame, int largura, int altura) {
        frame.setSize(largura, altura);
        frame.setLocationRelativeTo(null);
    }

    /**
     * Retorna a dimensão padrão das janelas.
     * 
     * @return Dimensão com largura e altura padrão
     */
    public static Dimension getDimensaoPadrao() {
        return new Dimension(LARGURA_PADRAO, ALTURA_PADRAO);
    }
}
