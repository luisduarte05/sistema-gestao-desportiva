package com.mycompany.projeto_ptda;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "Convocatoria")
public class Convocatoria {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idConvocatoria")
    private int idConvocatoria;
    
    @Column(name = "dataConvocatoria")
    @Temporal(TemporalType.DATE)
    private Date dataConvocatoria;
    
    @Column(name = "notas")
    private String notas;
    
    //ligacao ao jogo, one to one pq idJogo é unique (um jogo so tem uma convocatoria)
    @OneToOne
    @JoinColumn(name = "idJogo")
    private Jogo jogo;
    
    //liga a tabela convocatoriaJogador para obter a lista de jogadores convocados
    @ManyToMany
    @JoinTable(
        name = "ConvocatoriaJogador", 
        joinColumns = @JoinColumn(name = "idConvocatoria"), 
        inverseJoinColumns = @JoinColumn(name = "idJogador")
    )
    private List<Jogador> jogadoresConvocados = new ArrayList<>();
    
    
    //construtor vazio,OBRIGATÓRIO PARA O HIBERNATe
    public Convocatoria(){
    }
   
    
    public Convocatoria(Date dataConvocatoria, String notas, Jogo jogo){
        this.dataConvocatoria = dataConvocatoria;
        this.notas = notas;
        this.jogo= jogo;
    }
    
    //getters e setters
    public int getIdConvocatoria() {
        return idConvocatoria;
    }

    public void setIdConvocatoria(int idConvocatoria) {
        this.idConvocatoria = idConvocatoria;
    }

    public Date getDataConvocatoria() {
        return dataConvocatoria;
    }

    public void setDataConvocatoria(Date dataConvocatoria) {
        this.dataConvocatoria = dataConvocatoria;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

    public Jogo getJogo() {
        return jogo;
    }

    public void setJogo(Jogo jogo) {
        this.jogo = jogo;
    }
    
    public void addJogador(Jogador j){
        this.jogadoresConvocados.add(j);
    }
    
}
