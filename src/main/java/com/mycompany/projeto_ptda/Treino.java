
package com.mycompany.projeto_ptda;
import jakarta.persistence.*;
import java.util.Date;


@Entity
@Table(name = "Treino")
@PrimaryKeyJoinColumn(name = "idMarcacao") //id do treino é = ao id de marcacao

public class Treino extends Marcacao {
    @Column(name = "descricao")
    private String detalhesTreino;
    
    //ligacao a equipa
    @ManyToOne
    @JoinColumn(name = "idEquipa")    
    private Equipa equipa;
    
    //ligacao ao treinador
    @ManyToOne
    @JoinColumn(name = "idTreinador")
    private Treinador treinador;
    
    //construtor vazio,OBRIGATÓRIO PARA O HIBERNATe
    public Treino(){
        
    }

    public Treino(Campo campo,Utilizador utilizador, Date data, Date horaInicio, Date horaFim, String detalhesTreino, String estado, Equipa equipa, Treinador treinador){
        super(campo,utilizador,data,horaInicio,horaFim,"TREINO", estado);
        this.detalhesTreino= detalhesTreino; //tatico, fisico, bolas paradas, etc
        this.equipa= equipa;
        this.treinador= treinador;        
    }
    
    //getters e setters

    public String getDetalhesTreino() {
        return detalhesTreino;
    }

    public void setDetalhesTreino(String detalhesTreino) {
        this.detalhesTreino = detalhesTreino;
    }

    public Equipa getEquipa() {
        return equipa;
    }

    public void setEquipa(Equipa equipa) {
        this.equipa = equipa;
    }

    public Treinador getTreinador() {
        return treinador;
    }

    public void setTreinador(Treinador treinador) {
        this.treinador = treinador;
    }
    
    
    
    
}
