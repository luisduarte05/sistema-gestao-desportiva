package com.mycompany.projeto_ptda.dao;
import com.mycompany.projeto_ptda.HibernateUtil;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

//classe generica para as CRUD (Create, Read, Update, Delete)
//todas as outras DAO vao herdar desta
//<T> para identificar cada entidade (se e jogador, socio, noticia etc...)
public class GenericaDAO<T> {
    private final Class<T> classeEntidade;

    //construtor "obriga" a dizer qual e a classe
    public GenericaDAO(Class<T> classeEntidade) {
        this.classeEntidade= classeEntidade;
    }
    
    //guarda um novo objeto na base de dados
    public boolean criar(T entidade){
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx= null;
        try{
            tx= session.beginTransaction();
            session.save(entidade);
            tx.commit();
            return true;
        }catch(Exception e){
            if (tx != null) tx.rollback(); // desfaz se der erro
            e.printStackTrace();
            return false;
        }finally{
            session.close();
        }
    }
    
    //atuliza um objeto existente na BD
    public boolean atualizar(T entidade) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.update(entidade); // Ou session.merge(entidade) se houver problemas de sessão
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        } finally {
            session.close();
        }
    }
    
    //apaga um objeto da BD
    public boolean eliminar(T entidade) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.delete(entidade);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        } finally {
            session.close();
        }
    }
    
    
    //procura um objeto da BD pelo seu ID
    public T encontrarPorId(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(classeEntidade, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }
    
    //listar todos os registos da tabela
    public List<T> listarTodos() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            // Cria a query "FROM NomeDaClasse" (ex: FROM Jogador)
            Query<T> query = session.createQuery("from " + classeEntidade.getName(), classeEntidade);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }
    
}
