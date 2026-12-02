package com.mycompany.projeto_ptda;
import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "Noticia")
public class Noticia {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idNoticia")
    private int idNoticia;
    
    @Column(name = "titulo") 
    private String titulo;
    
    @Column(name = "corpo") 
    private String conteudo;
    
    @Column(name = "autor")     
    private String autor;
    
    @Column(name = "dataPublicacao")
    @Temporal(TemporalType.TIMESTAMP) // Apenas a Data - Dia/Mês/Ano    
    private Date dataPublicacao;
    
    //ligacao ao gestor
    @ManyToOne
    @JoinColumn(name = "idGestorEventos")
    private GestorDeEventos gestor;
    
    //construtor vazio,OBRIGATÓRIO PARA O HIBERNATe
    public Noticia() {}    
    
   
    
    public Noticia(String titulo, String conteudo,String autor,  Date dataPublicacao, GestorDeEventos gestor){
        this.titulo = titulo;
        this.conteudo = conteudo;
        this.autor= autor;
        this.dataPublicacao = dataPublicacao;
        this.gestor= gestor;
    }
    //getters setters
    public int getIdNoticia() {
        return idNoticia;
    }

    public void setIdNoticia(int idNoticia) {
        this.idNoticia = idNoticia;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getConteudo() {
        return conteudo;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Date getDataPublicacao() {
        return dataPublicacao;
    }

    public void setDataPublicacao(Date dataPublicacao) {
        this.dataPublicacao = dataPublicacao;
    }

    public GestorDeEventos getGestor() {
        return gestor;
    }

    public void setGestor(GestorDeEventos gestor) {
        this.gestor = gestor;
    }
}
