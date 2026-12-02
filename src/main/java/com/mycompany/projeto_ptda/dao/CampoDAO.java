package com.mycompany.projeto_ptda.dao;

import com.mycompany.projeto_ptda.Campo;
import com.mycompany.projeto_ptda.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

public class CampoDAO extends GenericaDAO<Campo> {

    public CampoDAO() {
        super(Campo.class); // informa que esta DAO lida com Campo
    }

    // Exemplo de método extra: buscar Campos por estado
    public java.util.List<Campo> buscarPorEstado(String estado) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            String hql = "FROM Campo c WHERE c.estado = :estado";
            Query<Campo> query = session.createQuery(hql, Campo.class);
            query.setParameter("estado", estado);
            return query.list();
        } finally {
            session.close();
        }
    }
}
