package com.mycompany.projeto_ptda;
import jakarta.persistence.*;


@Entity
@Table(name = "GestorEquipas")
@PrimaryKeyJoinColumn(name = "idUtilizador") //liga ao id da tabela utilizador
public class GestorDeEquipas extends Utilizador{
    
    //construtor vazio,OBRIGATÓRIO PARA O HIBERNATe
    public GestorDeEquipas() {}

    public GestorDeEquipas(int IdUtilizador, String nome, String email, String password) {
        super(IdUtilizador, nome, email, password, "GESTOR_EQUIPAS");
    }
    
}
