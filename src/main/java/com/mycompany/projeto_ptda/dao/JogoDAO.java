package com.mycompany.projeto_ptda.dao;

import com.mycompany.projeto_ptda.Jogo;
import com.mycompany.projeto_ptda.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class JogoDAO extends GenericaDAO<Jogo> {

    public JogoDAO() {
        super(Jogo.class); // informa que esta DAO trata de Jogo
    }

    // Buscar jogos por equipa
    public List<Jogo> buscarPorEquipa(int idEquipa) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            String hql = "FROM Jogo j WHERE j.equipa.idEquipa = :idEquipa";
            Query<Jogo> query = session.createQuery(hql, Jogo.class);
            query.setParameter("idEquipa", idEquipa);
            return query.list();
        } finally {
            session.close();
        }
    }

    // Buscar jogos por data
    public List<Jogo> buscarPorData(Date data) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            String hql = "FROM Jogo j WHERE j.dataJogo = :data";
            Query<Jogo> query = session.createQuery(hql, Jogo.class);
            query.setParameter("data", data);
            return query.list();
        } finally {
            session.close();
        }
    }

    // Buscar jogos por estado (Agendado, Finalizado, etc.)
    public List<Jogo> buscarPorEstado(String estado) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            String hql = "FROM Jogo j WHERE j.estado = :estado";
            Query<Jogo> query = session.createQuery(hql, Jogo.class);
            query.setParameter("estado", estado);
            return query.list();
        } finally {
            session.close();
        }
    }
}