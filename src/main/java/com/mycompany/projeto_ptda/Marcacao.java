
package com.mycompany.projeto_ptda;
import jakarta.persistence.*;
import java.util.Date;



@Entity
@Table(name = "Marcacao")
@Inheritance(strategy = InheritanceType.JOINED) // Fundamental porque Treino vai herdar de marcacao
public class Marcacao {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idMarcacao")
    private int idMarcacao;    
    
    //ligacao ao campo
    @ManyToOne
    @JoinColumn(name = "idCampo")
    private Campo campo;
    
    //ligacao ao utilizador
    @ManyToOne
    @JoinColumn(name = "idUtilizador")
    private Utilizador utilizador; 
    
    @Column(name = "data")
    @Temporal(TemporalType.DATE) // Apenas a Data - Dia/Mês/Ano
    private Date data;
    
    @Column(name = "horaInicio")
    @Temporal(TemporalType.TIME)//guarda apenas as  horas e minutos
    private Date horaInicio;
    
    @Column(name = "horaFim")
    @Temporal(TemporalType.TIME)//guarda apenas as  horas e minutos
    private Date horaFim;
    
    @Column(name = "descricao")
    private String descricao; //Jogo/Treino/Jogo-Amigavel
    
    @Column(name = "estado")
    private String estado; //Confirmada/Cancelada/Pendente
    
    //construtor vazio,OBRIGATÓRIO PARA O HIBERNATe
    public Marcacao(){
        
    }
    
    
    //construtor    
    public Marcacao(Campo campo, Utilizador utilizador, Date data, Date horaInicio, Date horaFim, String descricao, String estado){
        this.campo = campo;
        this.utilizador= utilizador;
        this.data= data;
        this.horaInicio= horaInicio;
        this.horaFim = horaFim;
        this.descricao = descricao;
        this.estado = estado;
    }

    //getters e setters
    public int getIdMarcacao() {
        return idMarcacao;
    }

    public void setIdMarcacao(int idMarcacao) {
        this.idMarcacao = idMarcacao;
    }

    public Campo getCampo() {
        return campo;
    }

    public void setCampo(Campo campo) {
        this.campo = campo;
    }

    public Utilizador getUtilizador() {
        return utilizador;
    }

    public void setUtilizador(Utilizador utilizador) {
        this.utilizador = utilizador;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public Date getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(Date horaInicio) {
        this.horaInicio = horaInicio;
    }

    public Date getHoraFim() {
        return horaFim;
    }

    public void setHoraFim(Date horaFim) {
        this.horaFim = horaFim;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    }
   
    