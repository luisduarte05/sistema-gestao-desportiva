package com.mycompany.projeto_ptda;
import jakarta.persistence.*;
import java.util.Calendar;
import java.util.Date;

@Entity
@Table(name = "Escalao")
public class Escalao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idEscalao") 
    private int idEscalao;
    
    @Column(name = "nome")
    private String nome; // Ex: "Sub-18", "Seniores"
    
    @Column(name = "idadeMinima")
    private int idadeMinima;
    
    @Column(name = "idadeMaxima")
    private int idadeMaxima;
  
    
    //construtor vazio,OBRIGATÓRIO PARA O HIBERNATe
    public Escalao() {}

    public Escalao(String nome, int idadeMinima, int idadeMaxima) {
        this.nome = nome;
        this.idadeMinima = idadeMinima;
        this.idadeMaxima = idadeMaxima;
    }
    
     public boolean isIdadeApropriada(Date dataNascimentoJogador){
        if(dataNascimentoJogador == null){
            // Assumimos que a data de nascimento é obrigatória para um Jogador
            return false;
        }
        
        //Calcular a idade atual do jogador (em anos completos)
        Calendar nascimento = Calendar.getInstance();
        nascimento.setTime(dataNascimentoJogador);
        Calendar hoje = Calendar.getInstance();

        int idade = hoje.get(Calendar.YEAR) - nascimento.get(Calendar.YEAR);
        
        // Comparar com os limites de idade de cada escalão
        return idade >= this.idadeMinima && idade <= this.idadeMaxima;
    }
    
    // Getters e Setters

    public int getIdEscalao() {
        return idEscalao;
    }

    public void setIdEscalao(int idEscalao) {
        this.idEscalao = idEscalao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdadeMinima() {
        return idadeMinima;
    }

    public void setIdadeMinima(int idadeMinima) {
        this.idadeMinima = idadeMinima;
    }

    public int getIdadeMaxima() {
        return idadeMaxima;
    }

    public void setIdadeMaxima(int idadeMaxima) {
        this.idadeMaxima = idadeMaxima;
    }
   
    
    
}
