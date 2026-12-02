package com.mycompany.projeto_ptda.dao;

import com.mycompany.projeto_ptda.Convocatoria;
import com.mycompany.projeto_ptda.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.List;

public class ConvocatoriaDAO extends GenericaDAO<Convocatoria> {

    public ConvocatoriaDAO() {
        super(Convocatoria.class); // informa que esta DAO trata de "Convocatoria"
    }

    // Procurar convocatória pelo id do jogo
    public Convocatoria encontrarPorIdJogo(int idJogo) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Convocatoria> query = session.createQuery(
                    "FROM Convocatoria c WHERE c.jogo.idJogo = :idJogo",
                    Convocatoria.class);
            query.setParameter("idJogo", idJogo);
            return query.uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }

    // Listar todas as convocatórias ordenadas por data
    public List<Convocatoria> listarOrdenadasPorData() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Convocatoria> query = session.createQuery(
                    "FROM Convocatoria c ORDER BY c.dataConvocatoria DESC",
                    Convocatoria.class);
            return query.list();
        } finally {
            session.close();
        }
    }

    // Procurar convocatórias por data
    public List<Convocatoria> buscarPorData(java.util.Date data) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Convocatoria> query = session.createQuery(
                    "FROM Convocatoria c WHERE c.dataConvocatoria = :data",
                    Convocatoria.class);
            query.setParameter("data", data);
            return query.list();
        } finally {
            session.close();
        }
    }
}
