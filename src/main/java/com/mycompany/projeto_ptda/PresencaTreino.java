package com.mycompany.projeto_ptda;
import jakarta.persistence.*;

@Entity
@Table(name = "PresencaTreino")
public class PresencaTreino {

    // CHAVE COMPOSTA, usa a classe PresencaTreinoId
    @EmbeddedId
    private PresencaTreinoId id;

    // LIGAÇÃO AO TREINO
    @ManyToOne
    @MapsId("idMarcacao") // idMarcacao da chave pertence a este Objeto
    @JoinColumn(name = "idMarcacao")
    private Treino treino;

    // LIGAÇÃO AO JOGADOR
    @ManyToOne
    @MapsId("idJogador") //idJogador da chave pertence a este Objeto
    @JoinColumn(name = "idJogador")
    private Jogador jogador;

    @Column(name = "presente")
    private boolean presente; // true = foi ao treino, false = faltou
    
    //construtor vazio,OBRIGATÓRIO PARA O HIBERNATe
    public PresencaTreino() {}


    public PresencaTreino(Treino treino, Jogador jogador, boolean presente) {
        this.treino = treino;
        this.jogador = jogador;
        this.presente = presente;
        // Cria a chave automaticamente
        this.id = new PresencaTreinoId(treino.getIdMarcacao(), jogador.getIdUtilizador());
    }

    // --- GETTERS E SETTERS ---
    public PresencaTreinoId getId() { return id; }
    public void setId(PresencaTreinoId id) { this.id = id; }

    public Treino getTreino() { return treino; }
    public void setTreino(Treino treino) { this.treino = treino; }

    public Jogador getJogador() { return jogador; }
    public void setJogador(Jogador jogador) { this.jogador = jogador; }

    public boolean isPresente() { return presente; }
    public void setPresente(boolean presente) { this.presente = presente; }
}
