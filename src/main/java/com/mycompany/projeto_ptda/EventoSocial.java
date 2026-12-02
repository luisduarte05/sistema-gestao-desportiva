package com.mycompany.projeto_ptda;
import jakarta.persistence.*;
import java.util.Date;


@Entity
@Table(name = "EventoSocial")
public class EventoSocial {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idEvento") 
    private int idEvento;
    
    @Column(name = "nome")
    private String nome;    
    
    @Column(name = "dataEvento")
    @Temporal(TemporalType.DATE) 
    private Date dataEvento;
    
    @Column(name = "horaInicio")
    @Temporal(TemporalType.TIME) // Apenas as horas
    private Date horaInicio;
    
    @Column(name = "horaFim")
    @Temporal(TemporalType.TIME) // Apenas as horas
    private Date horaFim;
    
    
    @Column(name = "local")    
    private String local;
    
    @Column(name = "descricao")
    private String descricao;
    
    
    @ManyToOne
    @JoinColumn(name = "idGestorEventos")
    private Utilizador gestorEventos;
 
     //construtor vazio,OBRIGATÓRIO PARA O HIBERNATe
    public EventoSocial() {}
    
    public EventoSocial(String nome, Date dataEvento, Date horaInicio, Date horaFim, String local, String descricao, Utilizador gestorEventos){
        this.nome = nome;
        this.dataEvento= dataEvento;
        this.horaInicio= horaInicio;
        this.horaFim = horaFim;
        this.local = local;
        this.descricao = descricao;
        this.gestorEventos= gestorEventos;
    }
    
    //getters e setters
    public int getIdEvento() {
        return idEvento;
    }

    public void setIdEvento(int idEvento) {
        this.idEvento = idEvento;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Date getDataEvento() {
        return dataEvento;
    }

    public void setDataEvento(Date dataEvento) {
        this.dataEvento = dataEvento;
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

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Utilizador getGestorEventos() {
        return gestorEventos;
    }

    public void setGestorEventos(Utilizador gestorEventos) {
        this.gestorEventos = gestorEventos;
    }
}
