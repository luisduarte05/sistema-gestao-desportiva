
package com.mycompany.projeto_ptda;
import jakarta.persistence.*;
import org.hibernate.Session;
import org.hibernate.query.Query;

@Entity
@Table (name= "Utilizador")
@Inheritance(strategy = InheritanceType.JOINED) // Define que os Filhos (Socio, Treinador) terão as suas próprias tabelas

public class Utilizador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // O ID é gerado automaticamente pelo MySQL
    @Column(name = "idUtilizador")
    protected int IdUtilizador; //estava private, mudei todas  para protected para socio conseguir aceder
    
    @Column(name = "nome", nullable = false)
    protected String nome;
    
    @Column(name = "email", unique = true, nullable = false)
    protected String email;
    
    @Column(name = "passwordHash", nullable = false) // Na nossa BD chama-se passwordHash
    protected String password; //guardamos o HASH (SHA-256)
    
    @Column(name = "tipoUtilizador")
    protected String tipoUtilizador; // socio, admin, treinador etc... 

    //construtor vazio (útil para Hibernate/ base de dados mais tarde)
    public Utilizador() {
    }
    
    //construtor para criar novos utilizadores

    public Utilizador(int IdUtilizador, String nome, String email, String password, String tipoUtilizador) {
        this.IdUtilizador = IdUtilizador;
        this.nome = nome;
        this.email = email;
        this.password = password;
        this.tipoUtilizador = tipoUtilizador;
    }
   
    //getters e setters 
    public int getId() {
        return IdUtilizador;
    }
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return password;
    }

    public void setPasswordHash(String passwordHash) {
        this.password = passwordHash;
    }
    
    public String getTipoUtilizador(){
        return tipoUtilizador; 
    }
    
    public void setTipoUtilizador(String tipoUtilizador){
        this.tipoUtilizador = tipoUtilizador;
    }
    
    //metodo para verificar o login 
    public Utilizador verificarLogin(String email, String passwordInserida){
        
        String passwordHasheada = PasswordHasher.hashSHA256(passwordInserida); 
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        try{
            String hql = "FROM Utilizador u WHERE u.email = :email AND u.password = :pass";
            Query<Utilizador> query = session.createQuery(hql, Utilizador.class);
            query.setParameter("email", email);
            query.setParameter("pass", passwordHasheada);
            
            return query.uniqueResult();
        } finally {
            session.close();
        }
        
    }
    
    public void setIdUtilizador(int IdUtilizador){
        this.IdUtilizador = IdUtilizador;
    }
    
    public int getIdUtilizador(){
        return IdUtilizador;
    }
   
}
