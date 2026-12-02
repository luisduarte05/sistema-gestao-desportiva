package com.mycompany.projeto_ptda.dao;

import com.mycompany.projeto_ptda.Jogador;
import com.mycompany.projeto_ptda.Equipa;
import com.mycompany.projeto_ptda.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.List;

public class JogadorDAO extends GenericaDAO<Jogador> {

    public JogadorDAO() {
        super(Jogador.class); // informa que esta DAO trata de "Jogador"
    }

    // Listar jogadores de uma equipa
    public List<Jogador> listarPorEquipa(Equipa equipa) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Jogador> query = session.createQuery(
                "FROM Jogador j WHERE j.equipaAtual = :equipa",
                Jogador.class
            );
            query.setParameter("equipa", equipa);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }

    // Listar jogadores sem equipa atribuída
    public List<Jogador> listarSemEquipa() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Jogador> query = session.createQuery(
                "FROM Jogador j WHERE j.equipaAtual IS NULL",
                Jogador.class
            );
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }

    // Pesquisar jogadores por posição
    public List<Jogador> listarPorPosicao(String posicao) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Jogador> query = session.createQuery(
                "FROM Jogador j WHERE j.posicao = :posicao",
                Jogador.class
            );
            query.setParameter("posicao", posicao);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }

    // Pesquisar jogadores por nome
    public List<Jogador> pesquisarPorNome(String nome) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Jogador> query = session.createQuery(
                "FROM Jogador j WHERE lower(j.nome) LIKE :nome",
                Jogador.class
            );
            query.setParameter("nome", "%" + nome.toLowerCase() + "%");
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }
}
