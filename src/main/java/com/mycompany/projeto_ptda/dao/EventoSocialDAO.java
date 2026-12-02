
package com.mycompany.projeto_ptda.dao;
import com.mycompany.projeto_ptda.EventoSocial; // Importa a entidade Evento Social
import com.mycompany.projeto_ptda.Utilizador; // Importa a entidade Utilizador
import com.mycompany.projeto_ptda.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.Date;
import java.util.List;

public class EventoSocialDAO extends GenericaDAO <EventoSocial> {
    public EventoSocialDAO(){
        super(EventoSocial.class); // informa que esta DAO trata de "Evento Social"
    }
    
    
    // Listar eventos por gestor
    public List<EventoSocial> listarPorGestor(Utilizador gestor) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<EventoSocial> query = session.createQuery(
                "FROM EventoSocial e WHERE e.gestorEventos = :gestor",
                EventoSocial.class
            );
            query.setParameter("gestor", gestor);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }
    
    
    // Pesquisar eventos por nome (ou parte)
    public List<EventoSocial> pesquisarPorNome(String nome) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<EventoSocial> query = session.createQuery(
                "FROM EventoSocial e WHERE lower(e.nome) LIKE :nome",
                EventoSocial.class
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
    
    
    
    // Listar eventos por local
    public List<EventoSocial> listarPorLocal(String local) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<EventoSocial> query = session.createQuery(
                "FROM EventoSocial e WHERE e.local = :local",
                EventoSocial.class
            );
            query.setParameter("local", local);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }
    
    
    
    // Listar eventos por data
    public List<EventoSocial> listarPorData(Date data) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<EventoSocial> query = session.createQuery(
                "FROM EventoSocial e WHERE DATE(e.dataEvento) = :data",
                EventoSocial.class
            );
            query.setParameter("data", data);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }
    
    
    //Listar eventos futuros
    public List<EventoSocial> listarEventosFuturos() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<EventoSocial> query = session.createQuery(
                "FROM EventoSocial e WHERE e.dataEvento >= CURRENT_DATE",
                EventoSocial.class
            );
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }
    
}
