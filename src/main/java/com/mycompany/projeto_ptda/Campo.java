
package com.mycompany.projeto_ptda;
import jakarta.persistence.*;


@Entity
@Table(name = "Campo")
public class Campo {
    
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name = "idCampo")
    private int idCampo;
    
    @Column(name = "nome")
    private String nome;
    
    @Column(name = "tipo")   
    private String tipo; //EX: BASKET/FUTEBOL(RELVA SINTETICA)/...
    
    @Column(name = "estado")
    private String estado; //DISPONIVEL OU INDISPONIVEL
    
    //construtor vazio,OBRIGATÓRIO PARA O HIBERNATe
    public Campo(){
        
    }
    
    public Campo (String nome, String tipo){
        this.nome = nome;
        this.tipo = tipo;
        this.estado = "DISPONIVEL"; // por defeito
    }
    
    
    //getters e setters
    public int getIdCampo(){
        return idCampo;
    }
    
    public void setIdCampo(int idCampo){
        this.idCampo = idCampo;
    }
    
    public String getNome(){
        return nome;
    }
    
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public String getTipo(){
        return tipo;
    }
    
    public void setTipo(String tipo){
        this.tipo = tipo;
    }
    
    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    
    public boolean definirDisponibilidade(String novoEstado) {
       
        if (novoEstado == null) {
            return false;
        }

        if (!novoEstado.equalsIgnoreCase("DISPONIVEL")
                && !novoEstado.equalsIgnoreCase("INDISPONIVEL")) {
            return false; // estado inválido
        }

        this.estado= novoEstado.toUpperCase();
        return true;
    }
    
}
