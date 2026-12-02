package com.mycompany.projeto_ptda.dao;

import com.mycompany.projeto_ptda.Equipa;
import com.mycompany.projeto_ptda.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

public class EquipaDAO extends GenericaDAO<Equipa> {

    public EquipaDAO() {
        super(Equipa.class); // informa que esta DAO trata de Equipa
    }

    // Buscar equipas por escalão
    public List<Equipa> buscarPorEscalao(int idEscalao) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            String hql = "FROM Equipa e WHERE e.escalao.idEscalao = :idEscalao";
            Query<Equipa> query = session.createQuery(hql, Equipa.class);
            query.setParameter("idEscalao", idEscalao);
            return query.list();
        } finally {
            session.close();
        }
    }

    // Buscar equipa pelo treinador
    public Equipa buscarPorTreinador(com.mycompany.projeto_ptda.Utilizador treinador) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            String hql = "FROM Equipa e WHERE e.treinador = :treinador";
            Query<Equipa> query = session.createQuery(hql, Equipa.class);
            query.setParameter("treinador", treinador);
            return query.uniqueResult();
        } finally {
            session.close();
        }
    }
}
