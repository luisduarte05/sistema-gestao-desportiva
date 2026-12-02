
package com.mycompany.projeto_ptda;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Equipa")
public class Equipa {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idEquipa")
    private int idEquipa;

    @Column(name = "nome")
    private String nome; // Ex: "Equipa A Seniores"
    
    //liga a tabela escalao pelo id 
    @ManyToOne
    @JoinColumn (name= "idEscalao")
    private Escalao escalao;
    
    //Se treinador pertence a equipa, precisamos desta ligacao
    @OneToOne
    @JoinColumn(name = "idTreinador") // Chave estrangeira para o Treinador
    private Treinador treinador;
    
    //Necessária para o Hibernate ligar à classe Jogador
    @OneToMany(mappedBy = "equipaAtual") 
    private List<Jogador> jogadores = new ArrayList<>();
    
    //construtor vazio,OBRIGATÓRIO PARA O HIBERNATe
    public Equipa() {
    }
    
    public Equipa(String nome, Escalao escalao, Treinador treinador) {
        this.nome = nome;
        this.escalao = escalao;
        this.treinador = treinador;
    }
    
    // Getters e Setters
    public int getIdEquipa() { return idEquipa; }
    public void setIdEquipa(int idEquipa) { this.idEquipa = idEquipa; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public Escalao getEscalao() { return escalao; }
    public void setEscalao(Escalao escalao) { this.escalao = escalao; }
    
    public Treinador getTreinador() { return treinador; }
    public void setTreinador(Treinador treinador) { this.treinador = treinador; }
    
    
    public Equipa criarEquipa(String nome, Escalao escalao, Treinador treinador) {
        Equipa nova = new Equipa(nome, escalao, treinador);
        return nova;
    }
    
}
