
package com.mycompany.projeto_ptda;
import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name= "Socio")
@PrimaryKeyJoinColumn(name = "idUtilizador") // Liga o ID desta tabela ao ID da tabela Utilizador

public class Socio extends Utilizador{
    @Column(name = "numSocio", unique = true, nullable = false)
    private int numeroSocio;
    
    @Column(name = "dataNascimento")
    @Temporal(TemporalType.DATE)// guarda apneas a data, sem as horas
    private Date dataNascimento;
    
    @Column(name = "contacto")
    private String contacto;
    
    @Column(name = "morada")
    private String morada;
    
    //construtor vazio,OBRIGATÓRIO PARA O HIBERNATe
    public Socio() {
    }

    public Socio(int IdUtilizador, String nome, String email,String password, int numeroSocio, String contacto, String morada, Date dataNascimento){
        //enviar a password para a classe "PAI"
        super(IdUtilizador,nome,email,password,"SOCIO");
        this.numeroSocio = numeroSocio;
        this.contacto = contacto;
        this.morada = morada;
        this.dataNascimento = dataNascimento;
    }
    
    //construtor Protected para a herança do jogador, permite que o jogador defina o seu proprio tipo 
    protected Socio(int IdUtilizador,String nome, String email, String password, int numeroSocio, String contacto, String morada, Date dataNascimento, String tipoPersonalizado){
        super(IdUtilizador, nome, email,password, tipoPersonalizado);
        this.numeroSocio = numeroSocio;
        this.contacto = contacto;
        this.morada = morada;
        this.dataNascimento = dataNascimento;
    }
    
    //getters e setters

    public int getNumeroSocio() {
        return numeroSocio;
    }

    public void setNumeroSocio(int numeroSocio) {
        this.numeroSocio = numeroSocio;
    }

    public Date getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(Date dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public String getMorada() {
        return morada;
    }

    public void setMorada(String morada) {
        this.morada = morada;
    }
    
    
}
