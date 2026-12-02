package com.mycompany.projeto_ptda;
import jakarta.persistence.*;

@Entity
@Table(name = "Treinador")
@PrimaryKeyJoinColumn(name = "idUtilizador") // Liga o ID desta tabela ao ID do Utilizador (Herança)

public class Treinador extends Utilizador {
    
    @Column(name = "areaEspecializacao")
    private String areaEspecializacao;
    
    @Column(name = "grauFormacao")
    private String grauFormacao;
    
    @Column(name = "salario")
    private double salario;
    
    //construtor vazio,OBRIGATÓRIO PARA O HIBERNATe
    public Treinador(){ 
    }
    
    public Treinador(int IdUtilizador, String nome, String email, String password,String areaEspecializacao, String grauFormacao, double salario) {
        super(IdUtilizador, nome, email, password, "TREINADOR");
        this.areaEspecializacao= areaEspecializacao;
        this.grauFormacao = grauFormacao;
        this.salario = salario;
    }

    public String getAreaEspecializacao() {
        return areaEspecializacao;
    }

    public void setAreaEspecializacao(String areaEspecializacao) {
        this.areaEspecializacao = areaEspecializacao;
    }

    public String getGrauFormacao() {
        return grauFormacao;
    }

    public void setGrauFormacao(String grauFormacao) {
        this.grauFormacao = grauFormacao;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
    
}
