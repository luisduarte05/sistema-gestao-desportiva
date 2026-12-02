
package com.mycompany.projeto_ptda;
import jakarta.persistence.*;

@Entity
@Table(name = "GestorCampos")
@PrimaryKeyJoinColumn(name = "idUtilizador") //liga ao id da tabela utilizador
public class GestorDeCampos extends Utilizador{
    
    //construtor vazio,OBRIGATÓRIO PARA O HIBERNATe
    public GestorDeCampos() {}

    public GestorDeCampos(int IdUtilizador, String nome, String email, String password) {
        super(IdUtilizador, nome, email, password, "GESTOR_CAMPOS");
    }
    
    
}
