
package com.mycompany.projeto_ptda;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    //objeto que gere as conexoes
    private static final SessionFactory sessionFactory;
    static {
        try {
            //  lê o hibernate.cfg.xml e tenta ligar à BD
            sessionFactory = new Configuration().configure().buildSessionFactory();
        } catch (Throwable ex) {
            // Se falhar (ex: password errada), mostra o erro na consola
            System.err.println("Erro ao iniciar a ligacao ao Hibernate: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    // Método para  pedir a conexão
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}

