package com.mycompany.projeto_ptda;
import jakarta.persistence.*;

@Entity
@Table(name= "GestorSocios")
@PrimaryKeyJoinColumn(name= "idUtilizador")
 class GestorDeSocios extends Utilizador {
    
   //construtor vazio,OBRIGATÓRIO PARA O HIBERNATe
    public GestorDeSocios() {
    }

    public GestorDeSocios(int IdUtilizador, String nome, String email, String password) {
        super(IdUtilizador, nome, email, password, "GESTOR_SOCIOS");
    }  
}
