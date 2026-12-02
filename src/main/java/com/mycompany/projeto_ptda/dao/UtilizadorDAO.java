
package com.mycompany.projeto_ptda.dao;
import com.mycompany.projeto_ptda.Utilizador; // Importa a entidade Utilizador
import com.mycompany.projeto_ptda.PasswordHasher;
import com.mycompany.projeto_ptda.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.List;

public class UtilizadorDAO extends GenericaDAO <Utilizador> {
    public UtilizadorDAO(){
        super(Utilizador.class); // informa que esta DAO trata de "Utilizador"
    }
    
    //verifica se o mail e a pass estao corretos
    //retorna o utilizador se for sucesso, null se falhar
    public Utilizador autenticar(String email, String password) {
        String passwordHasheada = PasswordHasher.hashSHA256(password);
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            // HQL: Linguagem de Query do Hibernate (usa os nomes da Classe Java, não da tabela SQL)
            String hql = "FROM Utilizador u WHERE u.email = :email AND u.password = :password";
            
            Query<Utilizador> query = session.createQuery(hql, Utilizador.class);
            query.setParameter("email", email);
            query.setParameter("password", passwordHasheada);
            
            // uniqueResult devolve o objeto se encontrar, ou null se não existir
            return query.uniqueResult(); 
            
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }
    
    //metodo muito util para verificar se um email ja existe
    public boolean existeEmail(String email) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            String hql = "SELECT 1 FROM Utilizador u WHERE u.email = :email";
            Query query = session.createQuery(hql);
            query.setParameter("email", email);
            return query.uniqueResult() != null;
        } finally {
            session.close();
        }
    }
    
    public Utilizador buscarPorEmailUnico(String email) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            String hql = "FROM Utilizador u WHERE u.email = :email";
            Query<Utilizador> query = session.createQuery(hql, Utilizador.class);
            query.setParameter("email", email);
            return query.uniqueResult();
        } finally {
            session.close();
        }
    }
    
    public Utilizador encontrarPorNome(String nome) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        try {

            String hql = "FROM Utilizador u WHERE u.nome = :nome";
            Query<Utilizador> query = session.createQuery(hql, Utilizador.class);
            query.setParameter("nome", nome);        

            return query.uniqueResult();
            
        } catch (Exception e) {
            System.err.println("Erro ao buscar por nome: " + e.getMessage());
            return null;
        } finally {
            session.close();
        }
    }
    
    //pesquisar por email
    public List<Utilizador> pesquisarPorEmail(String termo) {
    // Adiciona o caractere curinga '%' para buscar emails que contenham o termo
    String termoPesquisa = "%" + termo + "%"; 
    
    Session session = HibernateUtil.getSessionFactory().openSession();
    try {
        String hql = "FROM Utilizador u WHERE u.email LIKE :termo"; 
        
        Query<Utilizador> query = session.createQuery(hql, Utilizador.class);
        query.setParameter("termo", termoPesquisa);
        
        return query.list(); 
        
    } catch (Exception e) {
        e.printStackTrace();
        return null;
    } finally {
        session.close();
    }
}
}
