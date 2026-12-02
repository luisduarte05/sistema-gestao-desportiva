package com.mycompany.projeto_ptda.dao;

import com.mycompany.projeto_ptda.Treino;
import com.mycompany.projeto_ptda.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

public class TreinoDAO extends GenericaDAO<Treino> {

    public TreinoDAO() {
        super(Treino.class); // esta DAO lida com Treino
    }

    // Buscar treinos por equipa
    public java.util.List<Treino> buscarPorEquipa(int idEquipa) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            String hql = "FROM Treino t WHERE t.equipa.idEquipa = :idEquipa";
            Query<Treino> query = session.createQuery(hql, Treino.class);
            query.setParameter("idEquipa", idEquipa);
            return query.list();
        } finally {
            session.close();
        }
    }

    // Buscar treinos por treinador
    public java.util.List<Treino> buscarPorTreinador(int idTreinador) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            String hql = "FROM Treino t WHERE t.treinador.idUtilizador = :idTreinador";
            Query<Treino> query = session.createQuery(hql, Treino.class);
            query.setParameter("idTreinador", idTreinador);
            return query.list();
        } finally {
            session.close();
        }
    }
    
    public java.util.List<Treino> listarTreinosComDetalhes() {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
        // O JOIN FETCH garante que Equipa, Escalao e Campo vêm preenchidos
        String hql = "SELECT t FROM Treino t " +
                     "LEFT JOIN FETCH t.equipa e " +
                     "LEFT JOIN FETCH e.escalao esc " +
                     "LEFT JOIN FETCH t.campo c " +
                     "ORDER BY t.data ASC, t.horaInicio ASC";
        return session.createQuery(hql, Treino.class).list();
    } catch (Exception e) {
        e.printStackTrace();
        return null;
    }
}
    
}
