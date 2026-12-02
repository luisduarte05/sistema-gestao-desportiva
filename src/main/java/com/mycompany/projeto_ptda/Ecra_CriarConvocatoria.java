package com.mycompany.projeto_ptda;

import com.mycompany.projeto_ptda.dao.ConvocatoriaDAO;
import com.mycompany.projeto_ptda.dao.EquipaDAO;
import com.mycompany.projeto_ptda.dao.JogadorDAO;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Ecra_CriarConvocatoria extends javax.swing.JFrame {
    private Jogo jogoSelecionado;
    private java.util.List<Jogador> listaJogadoresEquipa;
    private final JogadorDAO jogadorDao = new JogadorDAO();
    private final ConvocatoriaDAO convocatoriaDao = new ConvocatoriaDAO();

    public Ecra_CriarConvocatoria() {
        initComponents();
        this.setSize(700, 500);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        carregarJogosPendentes();
        
        cmbJogos.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            cmbJogosActionPerformed(evt);
        }
    });
        
    }

    // <editor-fold defaultstate="collapsed" desc="Generated
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        jScrollPane1 = new javax.swing.JScrollPane();
        tabelaConvocatoria = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        txtNotas = new javax.swing.JTextField();
        btnVoltar = new javax.swing.JButton();
        btnPublicar = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        cmbJogos = new javax.swing.JComboBox<>();
        jPanel5 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));

        tabelaConvocatoria.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Nome", "Posição", "Convocar"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Boolean.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tabelaConvocatoria.setShowHorizontalLines(true);
        tabelaConvocatoria.setShowVerticalLines(true);
        jScrollPane1.setViewportView(tabelaConvocatoria);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setText("Notas:");

        btnVoltar.setBackground(new java.awt.Color(153, 0, 0));
        btnVoltar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnVoltar.setForeground(new java.awt.Color(255, 255, 255));
        btnVoltar.setText("Voltar");
        btnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarActionPerformed(evt);
            }
        });

        btnPublicar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnPublicar.setText("Publicar");
        btnPublicar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPublicarActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(0, 102, 51));

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Criar Convocatória");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(122, 122, 122))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addContainerGap())
        );

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Escolha o jogo:");

        cmbJogos.setBorder(new javax.swing.border.MatteBorder(null));

        jPanel5.setBackground(new java.awt.Color(102, 102, 102));
        jPanel5.setLayout(new java.awt.GridBagLayout());

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/mycompany/projeto_ptda/simboloPTDALOGIN.png"))); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(18, 38, 62, 0);
        jPanel5.add(jLabel13, gridBagConstraints);

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Clube desportivo");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 6, 0, 6);
        jPanel5.add(jLabel12, gridBagConstraints);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 459, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNotas))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(18, 18, 18)
                        .addComponent(cmbJogos, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnPublicar)
                        .addGap(18, 18, 18)
                        .addComponent(btnVoltar)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(cmbJogos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txtNotas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 119, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnPublicar)
                            .addComponent(btnVoltar)))
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnVoltarActionPerformed
        // volta para a dashboard de treinador
        new DashboardTreinador().setVisible(true);
        // fecha o ecra de convocatoria
        this.dispose();
    }// GEN-LAST:event_btnVoltarActionPerformed

    private void btnPublicarActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnPublicarActionPerformed
        try {
            // Criar a instância da Convocatória
            String notas = txtNotas.getText();
            Convocatoria novaConvocatoria = new Convocatoria(new Date(), notas, jogoSelecionado);

            //  Percorrer a tabela para ver quais jogadores foram selecionados
            DefaultTableModel model = (DefaultTableModel) tabelaConvocatoria.getModel();
            boolean algumSelecionado = false;

            for (int i = 0; i < model.getRowCount(); i++) {
                Boolean convocado = (Boolean) model.getValueAt(i, 2);

                if (convocado != null && convocado) {
                    Jogador j = listaJogadoresEquipa.get(i);
                    novaConvocatoria.addJogador(j);
                    algumSelecionado = true;
                }
            }

            if (!algumSelecionado) {
                JOptionPane.showMessageDialog(this, "Selecione pelo menos um jogador para a convocatória.");
                return;
            }

            // 3. Gravar na Base de Dados
            if (convocatoriaDao.criar(novaConvocatoria)) {
                JOptionPane.showMessageDialog(this,
                        "Convocatória publicada com sucesso para o jogo contra " + jogoSelecionado.getAdversario());
                new DashboardTreinador().setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao gravar convocatória.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro técnico: " + e.getMessage());
            e.printStackTrace();
        }
    }
    private void carregarJogosPendentes() {
        cmbJogos.removeAllItems();
        
        cmbJogos.addItem(new ItemJogo(-1, "Jogos"));
        
        org.hibernate.Session session = HibernateUtil.getSessionFactory().openSession();
        try {
        // Trazemos TUDO para testar se a lista enche
        String hql = "FROM Jogo ORDER BY dataJogo ASC"; 
        org.hibernate.query.Query<Jogo> query = session.createQuery(hql, Jogo.class);
        java.util.List<Jogo> lista = query.list();
        
        if (lista.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Aviso: Não foram encontrados jogos na BD.");
        }

        for (Jogo j : lista) {
            String dataStr = (j.getDataJogo() != null) ? j.getDataJogo().toString() : "Data N/A";
            String texto = j.getAdversario() + " - " + dataStr;
            
            cmbJogos.addItem(new ItemJogo(j.getIdJogo(), texto)); 
        }
        
        cmbJogos.setSelectedIndex(0);
        
        } catch (Exception e) {
        e.printStackTrace();
        javax.swing.JOptionPane.showMessageDialog(this, "Erro ao ler jogos: " + e.getMessage());
        } finally {
        session.close();
        }
    }
    
   private void cmbJogosActionPerformed(java.awt.event.ActionEvent evt) {  

    Object selecionado = cmbJogos.getSelectedItem();
    if (selecionado == null || !(selecionado instanceof ItemJogo)) {
        return;
    }
    
    ItemJogo item = (ItemJogo) selecionado;
    int idJogo = item.getId();
    
    if (idJogo == -1) {
        DefaultTableModel model = (DefaultTableModel) tabelaConvocatoria.getModel();
        model.setRowCount(0);
        this.jogoSelecionado = null;
        return;
    }
    
    org.hibernate.Session session = HibernateUtil.getSessionFactory().openSession();
    try {
        this.jogoSelecionado = session.get(Jogo.class, idJogo);
        
        if (this.jogoSelecionado.getEquipa() != null) {
            int idEquipa = this.jogoSelecionado.getEquipa().getIdEquipa();
            
            // Query simples sem filtros complexos primeiro
            String hql = "FROM Jogador j WHERE j.equipaAtual.idEquipa = " + idEquipa;
            
            org.hibernate.query.Query<Jogador> q = session.createQuery(hql, Jogador.class);
            this.listaJogadoresEquipa = q.list();
            
        } else {
            this.listaJogadoresEquipa = new java.util.ArrayList<>();
        }
        
        // Atualizar tabela
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tabelaConvocatoria.getModel();
        model.setRowCount(0);
        
        for (Jogador j : this.listaJogadoresEquipa) {

            String nomeOuEmail = (j.getNome() != null) ? j.getNome() : j.getEmail(); 
            model.addRow(new Object[]{ nomeOuEmail, j.getPosicao(), false });
        }
        
    } catch (Exception e) {
        System.err.println(">>> ERRO CRÍTICO NO CÓDIGO <<<");
        e.printStackTrace(); // Isto vai mostrar o erro vermelho no Output
        javax.swing.JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage());
    } finally {
        session.close();
        System.out.println(">>> FIM DA OPERAÇÃO <<<");
    }
}
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            // Passamos 'null' apenas para o ecrã não dar erro de compilação ao iniciar
            // sozinho
            new Ecra_CriarConvocatoria().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnPublicar;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JComboBox<Object> cmbJogos;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabelaConvocatoria;
    private javax.swing.JTextField txtNotas;
    // End of variables declaration//GEN-END:variables
}

class ItemJogo {
    private Object id; 
    private String descricao;

    public ItemJogo(Object id, String descricao) {
        this.id = id;
        this.descricao = descricao;
    }

    // Quando pedimos o ID, convertemo-lo para inteiro (int)
    public int getId() { 
        return Integer.parseInt(id.toString()); 
    }

    @Override
    public String toString() {
        return descricao; 
    }
}
