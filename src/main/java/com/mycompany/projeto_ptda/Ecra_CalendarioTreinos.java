
package com.mycompany.projeto_ptda;

import com.mycompany.projeto_ptda.dao.TreinoDAO;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class Ecra_CalendarioTreinos extends javax.swing.JFrame {

    // variavel para guardar de onde o utilizador veio
    // fundamental para sabermos se e visitante ou socio
    private String origem;

    private static final java.util.logging.Logger logger = java.util.logging.Logger
            .getLogger(Ecra_CalendarioTreinos.class.getName());

    public Ecra_CalendarioTreinos() {
        initComponents();
        this.setSize(975, 600);
        this.setResizable(false);  
        this.setLocationRelativeTo(null);
        this.origem = "VISITANTE"; // por defeito, assume que e visitante
        
        btnPetizes.addActionListener(evt -> filtrarPorEscalao("Petizes", btnPetizes));
    btnTraquinas.addActionListener(evt -> filtrarPorEscalao("Traquinas", btnTraquinas));
    btnBenjamins.addActionListener(evt -> filtrarPorEscalao("Benjamins", btnBenjamins));
    btnInfantis.addActionListener(evt -> filtrarPorEscalao("Infantis", btnInfantis));
    btnIniciados.addActionListener(evt -> filtrarPorEscalao("Iniciados", btnIniciados));
    btnJuvenis.addActionListener(evt -> filtrarPorEscalao("Juvenis", btnJuvenis));
    btnJuniores.addActionListener(evt -> filtrarPorEscalao("Juniores", btnJuniores));
    btnSeniores.addActionListener(evt -> filtrarPorEscalao("Seniores", btnSeniores));
        
        configurarEcra();
    }

    public Ecra_CalendarioTreinos(String origemRecebida) {
        initComponents();
        this.origem = origemRecebida; // guarda ou socio, ou visitante
                
        btnPetizes.addActionListener(e -> {  atualizarTabela("Petizes (Sub-7)"); });
        btnTraquinas.addActionListener(e -> {  atualizarTabela("Traquinas (Sub-9)"); });
        btnBenjamins.addActionListener(e -> {  atualizarTabela("Benjamins (Sub-11)"); });
        btnInfantis.addActionListener(e -> {  atualizarTabela("Infantis (Sub-13)"); });
        btnIniciados.addActionListener(e -> {  atualizarTabela("Iniciados (Sub-15)"); });
        btnJuvenis.addActionListener(e -> {  atualizarTabela("Juvenis (Sub-17)"); });
        btnJuniores.addActionListener(e -> {  atualizarTabela("Juniores (Sub-19)"); });
        btnSeniores.addActionListener(e -> {  atualizarTabela("Seniores"); });
        
        atualizarTabela(null); 
        
        configurarEcra();
    }
    
    private void configurarEcra() {
        WindowUtils.centralizarERedimensionar(this);

        // Configurar as colunas da tabela de HOJE
        String[] colunas = {"Hora","Campo","Escalão"};
        DefaultTableModel modelo = (DefaultTableModel) tabelaHoje.getModel();
        modelo.setColumnIdentifiers(colunas);

        atualizarTabela(null);
    }
    
    private void atualizarTabela(String filtroEscalao) {
        DefaultTableModel modelo = (DefaultTableModel) tabelaHoje.getModel();
        modelo.setRowCount(0);
        
        if (filtroEscalao == null) {
            jLabel2.setText("Treinos de hoje");
            modelo.setColumnIdentifiers(new String[]{"Hora", "Campo", "Escalão"});
        } else {
            jLabel2.setText("Treinos: " + filtroEscalao);
            modelo.setColumnIdentifiers(new String[]{"Data", "Hora", "Campo"});
        }
        
        TreinoDAO dao = new TreinoDAO();
        List<Treino> lista = dao.listarTreinosComDetalhes();

        SimpleDateFormat sdfData = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat sdfHora = new SimpleDateFormat("HH:mm");
        String hojeStr = sdfData.format(new Date());
        
        Date agora = new Date();
        
        java.util.Calendar cal = java.util.Calendar.getInstance();
        cal.set(java.util.Calendar.HOUR_OF_DAY, 0);
        cal.set(java.util.Calendar.MINUTE, 0);
        cal.set(java.util.Calendar.SECOND, 0);
        cal.set(java.util.Calendar.MILLISECOND, 0);
        Date dataHojeSemHoras = cal.getTime();
        
        if (lista == null) return;

        for (Treino t : lista) {
        // Aceder aos dados da classe Pai (Marcacao)
            if (t.getData() == null) continue;
            
            if (t.getData().before(dataHojeSemHoras)) {
                continue; 
            }
            
            String dataT = sdfData.format(t.getData());
            String nomeEscalao = (t.getEquipa() != null && t.getEquipa().getEscalao() != null) 
                             ? t.getEquipa().getEscalao().getNome() : "N/D";
            
            String horaStr = (t.getHoraInicio() != null) ? sdfHora.format(t.getHoraInicio()) : "--:--";
            String campoStr = (t.getCampo() != null) ? t.getCampo().getNome() : "Sem Campo";

            if (filtroEscalao == null) {
                if (dataT.equals(sdfData.format(agora))) {
                    modelo.addRow(new Object[]{horaStr, campoStr, nomeEscalao});
                }
            } else {
                if (nomeEscalao.equalsIgnoreCase(filtroEscalao)) {
                    modelo.addRow(new Object[]{dataT, horaStr, campoStr});
                }
            }
        }
    }
    
    private void filtrarPorEscalao(String nomeEscalao, javax.swing.JButton botaoClicado) {
    // 1. Feedback Visual: Resetar cores de todos e destacar o selecionado
    javax.swing.JButton[] botoes = {btnPetizes, btnTraquinas, btnBenjamins, btnInfantis, 
                                    btnIniciados, btnJuvenis, btnJuniores, btnSeniores};
    
    for (javax.swing.JButton b : botoes) {
        b.setBackground(new java.awt.Color(240, 240, 240)); // Cor padrão (cinza)
        b.setForeground(java.awt.Color.BLACK);
    }
    
    // Destacar o botão ativo
    botaoClicado.setBackground(new java.awt.Color(0, 102, 51)); // Verde escuro
    botaoClicado.setForeground(java.awt.Color.WHITE);

    // 2. Atualizar a tabela apenas com treinos desse escalão (independentemente de ser hoje)
    atualizarTabelaEscalao(nomeEscalao);
}
    
    private void atualizarTabelaEscalao(String nomeEscalao) {
    DefaultTableModel modelo = (DefaultTableModel) tabelaHoje.getModel();
    modelo.setRowCount(0);
    
    // Mudar cabeçalho para incluir a Data, já que não são apenas os de hoje
    String[] colunas = {"Data", "Hora", "Campo"};
    modelo.setColumnIdentifiers(colunas);

    TreinoDAO dao = new TreinoDAO();
    List<Treino> lista = dao.listarTodos();
    SimpleDateFormat sdfData = new SimpleDateFormat("dd/MM/yyyy");
    SimpleDateFormat sdfHora = new SimpleDateFormat("HH:mm");

    if (lista != null) {
        for (Treino t : lista) {
            String escTreino = (t.getEquipa() != null && t.getEquipa().getEscalao() != null) 
                               ? t.getEquipa().getEscalao().getNome() : "";

            if (escTreino.equalsIgnoreCase(nomeEscalao)) {
                String dataStr = (t.getData() != null) ? sdfData.format(t.getData()) : "N/D";
                String horaStr = (t.getHoraInicio() != null) ? sdfHora.format(t.getHoraInicio()) : "N/D";
                String nomeCampo = (t.getCampo() != null) ? t.getCampo().getNome() : "Desconhecido";

                modelo.addRow(new Object[]{dataStr, horaStr, nomeCampo});
            }
        }
    }
    
    // Atualizar o título para o utilizador saber o que está a ver
    jLabel2.setText("Treinos Agendados: " + nomeEscalao);
}
    
    /*private void abrirListaPorEscalao(String nomeEscalao) {
        // Abre o novo ecrã e manda o nome do escalão (ex: "Seniores")
        new Ecra_TreinosEscalao(nomeEscalao, this.origem).setVisible(true);
        this.dispose(); // Fecha este
    }*/


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        btnVoltar = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tabelaHoje = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        btnPetizes = new javax.swing.JButton();
        btnTraquinas = new javax.swing.JButton();
        btnBenjamins = new javax.swing.JButton();
        btnInfantis = new javax.swing.JButton();
        btnIniciados = new javax.swing.JButton();
        btnJuvenis = new javax.swing.JButton();
        btnJuniores = new javax.swing.JButton();
        btnSeniores = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));

        btnVoltar.setBackground(new java.awt.Color(153, 0, 0));
        btnVoltar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnVoltar.setForeground(new java.awt.Color(255, 255, 255));
        btnVoltar.setText("Voltar");
        btnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(0, 102, 51));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Calendário De Treinos");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(238, 238, 238))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addContainerGap())
        );

        tabelaHoje.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Hora", "Campo", "Escalão"
            }
        ));
        jScrollPane2.setViewportView(tabelaHoje);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("Treinos de hoje");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("Consulta de treinos por escalão");

        jPanel2.setLayout(new java.awt.GridLayout(4, 4));

        jButton1.setText("Treinos de Hoje");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        btnPetizes.setBackground(new java.awt.Color(0, 102, 51));
        btnPetizes.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnPetizes.setForeground(new java.awt.Color(255, 255, 255));
        btnPetizes.setText("Petizes");

        btnTraquinas.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnTraquinas.setText("Traquinas");

        btnBenjamins.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnBenjamins.setText("Benjamins");

        btnInfantis.setBackground(new java.awt.Color(0, 102, 51));
        btnInfantis.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnInfantis.setForeground(new java.awt.Color(255, 255, 255));
        btnInfantis.setText("Infantis");

        btnIniciados.setBackground(new java.awt.Color(0, 102, 51));
        btnIniciados.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnIniciados.setForeground(new java.awt.Color(255, 255, 255));
        btnIniciados.setText("Iniciados");

        btnJuvenis.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnJuvenis.setText("Juvenis");

        btnJuniores.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnJuniores.setText("Juniores");

        btnSeniores.setBackground(new java.awt.Color(0, 102, 51));
        btnSeniores.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSeniores.setForeground(new java.awt.Color(255, 255, 255));
        btnSeniores.setText("Seniores");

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
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(25, 25, 25)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(btnVoltar))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton1))
                            .addComponent(jScrollPane2)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnPetizes, javax.swing.GroupLayout.PREFERRED_SIZE, 367, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(0, 0, 0)
                                        .addComponent(btnTraquinas, javax.swing.GroupLayout.PREFERRED_SIZE, 367, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnBenjamins, javax.swing.GroupLayout.PREFERRED_SIZE, 367, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(0, 0, 0)
                                        .addComponent(btnInfantis, javax.swing.GroupLayout.PREFERRED_SIZE, 367, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnIniciados, javax.swing.GroupLayout.PREFERRED_SIZE, 367, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(0, 0, 0)
                                        .addComponent(btnJuvenis, javax.swing.GroupLayout.PREFERRED_SIZE, 367, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnJuniores, javax.swing.GroupLayout.PREFERRED_SIZE, 367, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(0, 0, 0)
                                        .addComponent(btnSeniores, javax.swing.GroupLayout.PREFERRED_SIZE, 367, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(jButton1))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnPetizes)
                            .addComponent(btnTraquinas))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnBenjamins)
                            .addComponent(btnInfantis))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnIniciados)
                            .addComponent(btnJuvenis))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnJuniores)
                            .addComponent(btnSeniores))
                        .addGap(18, 18, 18)
                        .addComponent(btnVoltar))
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        atualizarTabela(null);
    }//GEN-LAST:event_jButton1ActionPerformed

/*private void btnPetizesActionPerformed(java.awt.event.ActionEvent evt) {                                           
        abrirListaPorEscalao("Petizes");
    }                                          

    private void btnTraquinasActionPerformed(java.awt.event.ActionEvent evt) {                                             
        abrirListaPorEscalao("Traquinas");
    }                                            

    private void btnBenjaminsActionPerformed(java.awt.event.ActionEvent evt) {                                             
        abrirListaPorEscalao("Benjamins");
    }                                            

    private void btnInfantisActionPerformed(java.awt.event.ActionEvent evt) {                                            
        abrirListaPorEscalao("Infantis");
    }                                           

    private void btnIniciadosActionPerformed(java.awt.event.ActionEvent evt) {                                             
        abrirListaPorEscalao("Iniciados");
    }                                            

    private void btnJuvenisActionPerformed(java.awt.event.ActionEvent evt) {                                           
        abrirListaPorEscalao("Juvenis");
    }                                          

    private void btnJunioresActionPerformed(java.awt.event.ActionEvent evt) {                                            
        abrirListaPorEscalao("Juniores");
    }                                           

    private void btnSenioresActionPerformed(java.awt.event.ActionEvent evt) {                                            
        abrirListaPorEscalao("Seniores");
    }     */                                      

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {                                          
        if ("SOCIO".equals(this.origem)) {
            new DashboardSocio().setVisible(true);
        } else {
            new Ecra_Inicial().setVisible(true);
        }
        this.dispose();
    }


    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new Ecra_CalendarioTreinos().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBenjamins;
    private javax.swing.JButton btnInfantis;
    private javax.swing.JButton btnIniciados;
    private javax.swing.JButton btnJuniores;
    private javax.swing.JButton btnJuvenis;
    private javax.swing.JButton btnPetizes;
    private javax.swing.JButton btnSeniores;
    private javax.swing.JButton btnTraquinas;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tabelaHoje;
    // End of variables declaration//GEN-END:variables
}
