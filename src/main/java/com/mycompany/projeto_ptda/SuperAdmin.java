
package com.mycompany.projeto_ptda;
import jakarta.persistence.*;

@Entity
@Table(name = "SuperAdmin")
@PrimaryKeyJoinColumn(name = "idUtilizador") //liga ao id utilizador
public class SuperAdmin extends Utilizador {
    
    @Column(name = "administracaoGlobal")
    private String administracaoGlobal;
    
    //construtor vazio,OBRIGATÓRIO PARA O HIBERNATe
    public SuperAdmin(){  
    }
    public SuperAdmin(int IdUtilizador, String nome, String email, String password, String administracaoGlobal) {
         // super envia os dados para a classe Pai (Utilizador)
        super(IdUtilizador, nome, email, password, "SUPER_ADMIN"); 
        this.administracaoGlobal= administracaoGlobal;
    }
    
    //getters e settters
    public String getAdministracaoGlobal() {
        return administracaoGlobal;
    }

    public void setAdministracaoGlobal(String administracaoGlobal) {
        this.administracaoGlobal = administracaoGlobal;
    }
    
    
}
