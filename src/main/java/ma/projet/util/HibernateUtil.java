package ma.projet.util;

import javax.persistence.*;

public class HibernateUtil {
    private static EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("stockPU");

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public static void close() {
        emf.close();
    }
}