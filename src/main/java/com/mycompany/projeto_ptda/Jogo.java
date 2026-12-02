package com.mycompany.projeto_ptda;
import jakarta.persistence.*;
import java.util.Date;


@Entity
@Table(name = "Jogo")
public class Jogo {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "idJogo")
        private int idJogo;
        
        @Column(name = "dataJogo")
        @Temporal(TemporalType.DATE) // Guarda apenas Dia/Mês/Ano
        private Date dataJogo;
        
        @Column(name = "horaJogo")
        @Temporal(TemporalType.TIME) // Guarda apenas Horas-Minutos e segundos   
        private Date horaJogo;
        
        @Column(name = "local") 
        private String local;
        
        @Column(name = "adversario")
        private String adversario;
        
        @Column(name = "tipoCompeticao")
        private String tipoCompeticao;
        
        @Column(name = "estado")
        private String estado; //agendado, finalizado ... 
        
        @Column(name = "resultado")
        private String resultado;
        
       //relacao obrigatoria
        @ManyToOne
        @JoinColumn (name = "idEquipa")
        private Equipa equipa;
        
        //construtor vazio,OBRIGATÓRIO PARA O HIBERNATe
        public Jogo(){
            
        }
        
        public Jogo (Date dataJogo,Date horaJogo, String local, String adversario, String tipoCompeticao,Equipa equipa){
            this.dataJogo = dataJogo;
            this.horaJogo = horaJogo;
            this.local = local;
            this.adversario = adversario;
            this.tipoCompeticao = tipoCompeticao;
            this.equipa= equipa;
            this.estado = "Agendado"; //default
            this.resultado = "0-0"; //valor inicial da variavel resultado 
        }

    public int getIdJogo() {
        return idJogo;
    }

    public void setIdJogo(int idJogo) {
        this.idJogo = idJogo;
    }

    public Date getDataJogo() {
        return dataJogo;
    }

    public void setDataJogo(Date dataJogo) {
        this.dataJogo = dataJogo;
    }

    public Date getHoraJogo() {
        return horaJogo;
    }

    public void setHoraJogo(Date horaJogo) {
        this.horaJogo = horaJogo;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getAdversario() {
        return adversario;
    }

    public void setAdversario(String adversario) {
        this.adversario = adversario;
    }

    public String getTipoCompeticao() {
        return tipoCompeticao;
    }

    public void setTipoCompeticao(String tipoCompeticao) {
        this.tipoCompeticao = tipoCompeticao;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public Equipa getEquipa() {
        return equipa;
    }

    public void setEquipa(Equipa equipa) {
        this.equipa = equipa;
    }
             
       
}
