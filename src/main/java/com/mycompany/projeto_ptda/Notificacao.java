package com.mycompany.projeto_ptda;
import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "Notificacao")
public class Notificacao {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idNotificacao")   
    private int idNotificacao;
    
    @Column(name = "tipo")
    private String tipo;
    
    @Column(name = "mensagem")
    private String mensagem;
    
    @Column(name = "dataEnvio")
    @Temporal(TemporalType.DATE)
    private Date dataEnvio;
    
    @Column(name = "estado")
    private String estado; //enviada, pendente, erro... 
    
    //ligacao ao utilizador
    @ManyToOne
    @JoinColumn(name = "idUtilizador")
    private Utilizador utilizador;
    
     //construtor vazio,OBRIGATÓRIO PARA O HIBERNATe
    public Notificacao() {}   
   
    public Notificacao(String tipo, String mensagem, Date dataEnvio, String estado,Utilizador utilizador){
        this.tipo = tipo;
        this.mensagem = mensagem;
        this.dataEnvio = dataEnvio;
        this.estado = estado;
        this.utilizador= utilizador;
    }
   
    //SIMULAÇÂO DE ENVIO DE SMS E DE EMAIL
    public boolean enviarSMS() {
        // Verifica se o tipo corresponde
        if (!"SMS".equalsIgnoreCase(this.tipo)) {
            return false;
        }
        // Simulação do envio
        System.out.println("Enviando SMS: " + this.mensagem);

        // Atualizar estado
        this.estado = "ENVIADA";
        this.dataEnvio = new Date();

        return true;
    }
    
    public boolean enviarEmail() {
        // Verifica se o tipo corresponde
        if (!"EMAIL".equalsIgnoreCase(this.tipo)) {
            return false;
        }

        // Simulação do envio
        System.out.println("Enviando Email: " + this.mensagem);

        // Atualizar estado
        this.estado = "ENVIADA";
        this.dataEnvio = new Date();

        return true;
    }
     //getters e setters
    public int getIdNotificacao() {
        return idNotificacao;
    }

    public void setIdNotificacao(int idNotificacao) {
        this.idNotificacao = idNotificacao;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public Date getDataEnvio() {
        return dataEnvio;
    }

    public void setDataEnvio(Date dataEnvio) {
        this.dataEnvio = dataEnvio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Utilizador getUtilizador() {
        return utilizador;
    }

    public void setUtilizador(Utilizador utilizador) {
        this.utilizador = utilizador;
    }
       
    
}
