
package com.mycompany.projeto_ptda;

public class PROJETO_PTDA {

    public static void main(String[] args) {
        // teste de ligacao a BD
        System.out.println("A tentar ligar a base de dados!");
        try {
            // tenta obter uma sessao
            HibernateUtil.getSessionFactory().openSession();
            System.out.println(">>> SUCESSO: LIGAÇÃO ESTABELECIDA! <<<");
            System.out.println(">>> A Base de Dados esta pronta a usar. <<<");
        } catch (Exception e) {
            System.out.println("Nao foi possivel ligar a base de dados!");
            return;
        }

        try {
            javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
        } catch (Exception ex) {
            System.err.println("Erro ao carregar FlatLaf");
        }
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                // cria a janela de login
                Ecra_Inicial inicio = new Ecra_Inicial();

                // mostra a janela
                inicio.setVisible(true);
            }
        });
    }
}
