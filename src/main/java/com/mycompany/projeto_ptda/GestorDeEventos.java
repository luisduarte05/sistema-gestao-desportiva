
package com.mycompany.projeto_ptda;
import jakarta.persistence.*;


@Entity
@Table(name = "GestorEventos")
@PrimaryKeyJoinColumn(name = "idUtilizador") //liga ao id da tabela utilizador
public class GestorDeEventos extends Utilizador {
    
    @Column(name = "especializacao") 
    private String especializacao;
    
    //construtor vazio,OBRIGATÓRIO PARA O HIBERNATe
    public GestorDeEventos() {}

    public GestorDeEventos(int IdUtilizador, String nome, String email, String password, String especializacao) {
        
        super(IdUtilizador, nome, email, password, "GESTOR_EVENTOS");
        this.especializacao= especializacao;
    }

    public String getEspecializacao() {
        return especializacao;
    }
    
    public void setEspecializacao(String especializacao) {
        this.especializacao = especializacao;
    }
}
