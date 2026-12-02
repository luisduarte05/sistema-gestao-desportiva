package com.mycompany.projeto_ptda;
import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "Disponibilidade")
public class Disponibilidade {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idDisponibilidade")
    private int idDisponibilidade;
    
    //ligacao ao campo- idCampo na BD
    @ManyToOne
    @JoinColumn(name = "idCampo")
    private Campo campo;
    
    @Column(name = "diaSemana")
    private String diaSemana;
    
    @Column(name = "data")
    @Temporal(TemporalType.DATE) // Apenas a Data - Dia/Mês/Ano
    private Date data;

    @Column(name = "horaInicio")
    @Temporal(TemporalType.DATE) // Apenas as horas
    private Date horaInicio;
    
    @Column(name = "horaFim")
    @Temporal(TemporalType.DATE) // Apenas as horas
    private Date horaFim;
    
    
    public Disponibilidade() {
    }
    
    public Disponibilidade(Campo campo,String diaSemana, Date data, Date horaInicio, Date horaFim) {
        this.campo= campo;
        this.diaSemana = diaSemana;
        this.data= data;
        this.horaInicio = horaInicio;
        this.horaFim = horaFim;
    }
    
    // Getters e Setters    
    public int getIdDisponibilidade() {
        return idDisponibilidade;
    }

    public void setIdDisponibilidade(int idDisponibilidade) {
        this.idDisponibilidade = idDisponibilidade;
    }

    public String getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(String diaSemana) {
        this.diaSemana = diaSemana;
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

    public Campo getCampo() {
        return campo;
    }

    public void setCampo(Campo campo) {
        this.campo = campo;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }
}