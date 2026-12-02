package com.mycompany.projeto_ptda.dao;

import com.mycompany.projeto_ptda.Socio;
import com.mycompany.projeto_ptda.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.List;

public class SocioDAO extends GenericaDAO<Socio> {

    public SocioDAO() {
        super(Socio.class); // informa que esta DAO trata de "Socio"
    }

    // Procurar sócio pelo número de sócio
    public Socio encontrarPorNumeroSocio(int numeroSocio) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Socio> query = session.createQuery(
                "FROM Socio s WHERE s.numeroSocio = :num",
                Socio.class
            );
            query.setParameter("num", numeroSocio);
            return query.uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }

    // Verificar se já existe um número de sócio
    public boolean existeNumeroSocio(int numeroSocio) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query query = session.createQuery(
                "SELECT 1 FROM Socio s WHERE s.numeroSocio = :num"
            );
            query.setParameter("num", numeroSocio);
            return query.uniqueResult() != null;
        } finally {
            session.close();
        }
    }

    // Listar todos os sócios ordenados por número de sócio
    public List<Socio> listarOrdenadosPorNumero() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Socio> query = session.createQuery(
                "FROM Socio s ORDER BY s.numeroSocio",
                Socio.class
            );
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }

    // Pesquisar sócios por nome (ou parte do nome)
    public List<Socio> pesquisarPorNome(String nome) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Socio> query = session.createQuery(
                "FROM Socio s WHERE lower(s.nome) LIKE :nome",
                Socio.class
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
