
package com.mycompany.projeto_ptda;
import java.util.Date;
import jakarta.persistence.*;


@Entity
@Table(name = "Jogador")
@PrimaryKeyJoinColumn(name = "idUtilizador") // Liga ao Sócio (que liga ao Utilizador)
public class Jogador extends Socio{
    
    @Column(name = "posicao")
    private String posicao;
    
    @Column(name = "dataUltimoTreino")
    @Temporal(TemporalType.DATE) // Guarda apenas a data, sem as horas
    private Date dataUltimoTreino;
    
    //A tabela tem a coluna 'idEquipa', o Hibernate liga isso ao objeto Equipa
    @ManyToOne
    @JoinColumn(name = "idEquipa")
    private Equipa equipaAtual;
    
    //construtor vazio,OBRIGATÓRIO PARA O HIBERNATe
    public Jogador() {
    }
    
    public Jogador(String posicao, int IdUtilizador, String nome, String email, String password, int numeroSocio, String contacto, String morada, Date dataNascimento) {
        
         // Chama o construtor PROTECTED da classe Pai (Socio)
        super(IdUtilizador, nome, email, password, numeroSocio, contacto, morada, dataNascimento, "JOGADOR");
        
        //inicializar os atributos do jogador
        this.posicao = posicao;
        this.dataUltimoTreino = null; //inicialmente a null porque o jogador ainda nao teve treinos 
    }

    public String getPosicao() {
        return posicao;
    }

    public void setPosicao(String posicao) {
        this.posicao = posicao;
    }

    public Date getDataUltimoTreino() {
        return dataUltimoTreino;
    }

    public void setDataUltimoTreino(Date dataUltimoTreino) {
        this.dataUltimoTreino = dataUltimoTreino;
    }
    
    public void setEquipaAtual(Equipa equipa) {
        this.equipaAtual = equipa;
    }
    
    public Equipa getEquipaAtual() {
        return equipaAtual;
    }    
}
