package com.mycompany.projeto_ptda.dao;

import com.mycompany.projeto_ptda.Treinador;
import com.mycompany.projeto_ptda.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.List;

public class TreinadorDAO extends GenericaDAO<Treinador> {

    public TreinadorDAO() {
        super(Treinador.class); // informa que esta DAO trata de "Treinador"
    }

    // Listar todos os treinadores
    public List<Treinador> listarTodosTreinadores() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Treinador> query = session.createQuery(
                "FROM Treinador t",
                Treinador.class
            );
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }

    // Pesquisar treinadores por área de especialização
    public List<Treinador> listarPorEspecializacao(String especializacao) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Treinador> query = session.createQuery(
                "FROM Treinador t WHERE lower(t.areaEspecializacao) LIKE :esp",
                Treinador.class
            );
            query.setParameter("esp", "%" + especializacao.toLowerCase() + "%");
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }

    // Pesquisar treinadores por nome
    public List<Treinador> pesquisarPorNome(String nome) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Treinador> query = session.createQuery(
                "FROM Treinador t WHERE lower(t.nome) LIKE :nome",
                Treinador.class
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
