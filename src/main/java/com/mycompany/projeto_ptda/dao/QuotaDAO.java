
package com.mycompany.projeto_ptda.dao;
import com.mycompany.projeto_ptda.Quota; // Importa a entidade Quota
import com.mycompany.projeto_ptda.Socio; // Importa a entidade Socio
import com.mycompany.projeto_ptda.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.Date;
import java.util.List;
import org.hibernate.Transaction;

public class QuotaDAO extends GenericaDAO <Quota> {
    public QuotaDAO(){
        super(Quota.class); // informa que esta DAO trata de "Quota"
    }
    
    
    // Listar quotas de um sócio
    public List<Quota> listarPorSocio(Socio socio) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Quota> query = session.createQuery(
                "FROM Quota q WHERE q.socio = :socio",
                Quota.class
            );
            query.setParameter("socio", socio);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }
    
    
    // Listar quotas EM FALTA
    public List<Quota> listarQuotasEmFalta() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Quota> query = session.createQuery(
                "FROM Quota q WHERE q.estado = 'EM_FALTA'",
                Quota.class
            );
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }
    
    
    // Listar quotas EM FALTA de um sócio
    public List<Quota> listarEmFaltaPorSocio(Socio socio) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Quota> query = session.createQuery(
                "FROM Quota q WHERE q.socio = :socio AND q.estado = 'EM_FALTA'",
                Quota.class
            );
            query.setParameter("socio", socio);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }
    
    
    //Listar quotas pagas
    public List<Quota> listarQuotasPagas() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Quota> query = session.createQuery(
                "FROM Quota q WHERE q.estado = 'PAGA'",
                Quota.class
            );
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }
    
    public void eliminarQuotasDeSocio(Socio socio) {
        Transaction t = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            t = session.beginTransaction();
        
            String hql = "DELETE FROM Quota q WHERE q.socio = :socio";
        
            session.createMutationQuery(hql)
                .setParameter("socio", socio)
                .executeUpdate();
               
            t.commit();
        } catch (Exception e) {
            if (t != null) t.rollback();
            throw e;
        }
    }
    
    public boolean jaExisteQuota(Socio socio, int mes, int ano) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // HQL que extrai o mês e ano da data de vencimento
            String hql = "SELECT count(q) FROM Quota q WHERE q.socio = :socio " +
                     "AND MONTH(q.dataVencimento) = :mes " +
                     "AND YEAR(q.dataVencimento) = :ano";
        
            Long count = session.createQuery(hql, Long.class)
                            .setParameter("socio", socio)
                            .setParameter("mes", mes)
                            .setParameter("ano", ano)
                            .uniqueResult();
            return count > 0;
        }
    }    
}
