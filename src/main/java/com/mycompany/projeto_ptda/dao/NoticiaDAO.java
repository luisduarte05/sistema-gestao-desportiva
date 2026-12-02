
package com.mycompany.projeto_ptda.dao;
import com.mycompany.projeto_ptda.Noticia; // Importa a entidade Utilizador
import com.mycompany.projeto_ptda.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.Date;
import java.util.List;

public class NoticiaDAO extends GenericaDAO <Noticia> {
    public NoticiaDAO(){
        super(Noticia.class); // informa que esta DAO trata de "Noticia"
    }
    
    
    // Listar notícias por autor
    public List<Noticia> listarPorAutor(String autor) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Noticia> query = session.createQuery(
                "FROM Noticia n WHERE n.autor = :autor", Noticia.class
            );
            query.setParameter("autor", autor);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }
    
    
    // Pesquisar notícias por título (ou parte dele)
    public List<Noticia> pesquisarPorTitulo(String titulo) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Noticia> query = session.createQuery(
                "FROM Noticia n WHERE lower(n.titulo) LIKE :titulo", Noticia.class
            );
            query.setParameter("titulo", "%" + titulo.toLowerCase() + "%");
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }
    
    
    // Listar notícias por data (mesmo dia)
     public List<Noticia> listarPorData(Date data) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Noticia> query = session.createQuery(
                "FROM Noticia n WHERE DATE(n.dataPublicacao) = :data",
                Noticia.class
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
    
}

