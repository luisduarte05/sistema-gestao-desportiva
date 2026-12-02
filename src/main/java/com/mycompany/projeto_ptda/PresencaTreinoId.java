package com.mycompany.projeto_ptda;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class PresencaTreinoId implements Serializable {
    
    private int idMarcacao;
    private int idJogador;

    public PresencaTreinoId() {}

    public PresencaTreinoId(int idMarcacao, int idJogador) {
        this.idMarcacao = idMarcacao;
        this.idJogador = idJogador;
    }

    // O Hibernate exige Equals e HashCode para chaves compostas
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PresencaTreinoId that = (PresencaTreinoId) o;
        return idMarcacao == that.idMarcacao && idJogador == that.idJogador;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idMarcacao, idJogador);
    }
    
    // Getters e Setters
    public int getIdMarcacao() { return idMarcacao; }
    public void setIdMarcacao(int idMarcacao) { this.idMarcacao = idMarcacao; }
    public int getIdJogador() { return idJogador; }
    public void setIdJogador(int idJogador) { this.idJogador = idJogador; }
}
