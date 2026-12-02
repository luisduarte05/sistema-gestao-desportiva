package com.mycompany.projeto_ptda;
import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "Quota")
public class Quota {    
   
    @ManyToOne
    @JoinColumn(name = "idSocio")
    private Socio socio;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idQuota")
    private int idQuota;
    
    @Column(name = "ano")
    private int ano;
    
    @Column(name = "valor")
    private Double valor;
    
    @Column(name = "dataVencimento")
    @Temporal(TemporalType.DATE)
    private Date dataVencimento; // Data até a qual a quota é válida ou deve ser paga
    
    @Column(name = "dataPagamento")
    @Temporal(TemporalType.DATE)
    private Date dataPagamento;
    
    @Column(name = "estadoPagamento")
    private String estado; // Ex: "PAGA", "EM_FALTA", "ANULADA"
    
    @Column(name = "metodoPagamento")
    private String metodoPagamento;
    
    @Column(name = "justificacao")
    private String justificacaoAnulacao;
 
    
    //construtor vazio,OBRIGATÓRIO PARA O HIBERNATe
    public Quota(){}
    
    public Quota(Socio socio, int ano, Double valor, Date dataVencimento, Date dataPagamento, String estado) {
        this.socio = socio;
        this.ano = ano;
        this.valor = valor;
        this.dataVencimento = dataVencimento;
        this.dataPagamento = null; //inicialmente nao esta paga
        this.estado = estado;
    }
    
    public boolean registarPagamento(Date dataPagamento) {
        // Não pode pagar uma quota anulada
        if ("ANULADA".equalsIgnoreCase(this.estado)) {
            return false;
        }    
        this.dataPagamento = dataPagamento;
        this.estado = "PAGA";
        return true;
    }
    
    public boolean anular(String justificacao) {
        // Se já está anulada, não faz nada
        if ("ANULADA".equalsIgnoreCase(this.estado)) {
            return false;
        }

        this.estado = "ANULADA";
        this.justificacaoAnulacao = justificacao;
        this.dataPagamento = null; // Pagamento deixa de contar
        return true;
    }
    
    //getters e setters
    public Socio getSocio() {
        return socio;
    }

    public void setSocio(Socio socio) {
        this.socio = socio;
    }

    public int getIdQuota() {
        return idQuota;
    }

    public void setIdQuota(int idQuota) {
        this.idQuota = idQuota;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public Date getDataVencimento() {
        return dataVencimento;
    }

    public void setDataVencimento(Date dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public Date getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(Date dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getMetodoPagamento() {
        return metodoPagamento;
    }

    public void setMetodoPagamento(String metodoPagamento) {
        this.metodoPagamento = metodoPagamento;
    }

    public String getJustificacaoAnulacao() {
        return justificacaoAnulacao;
    }

    public void setJustificacaoAnulacao(String justificacaoAnulacao) {
        this.justificacaoAnulacao = justificacaoAnulacao;
    }
    
}


