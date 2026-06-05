package ma.projet.service;

import javax.persistence.EntityManager;
import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.Categorie;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;

import java.sql.Date;
import java.util.List;

public class CategorieService implements IDao<Categorie> {

    @Override
    public boolean create(Categorie o) {
        EntityManager em = HibernateUtil.getEntityManager();

        try {
            em.getTransaction().begin();
            em.persist(o);
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            em.getTransaction().rollback();
            return false;
        } finally { em.close(); }
    }

    @Override
    public boolean update(Categorie o) {

        EntityManager em = HibernateUtil.getEntityManager();

        try {
            em.getTransaction().begin();
            em.merge(o);
            em.getTransaction().commit();
            return true;
        }catch (Exception e){
            em.getTransaction().rollback();
            return false;
        } finally { em.clear();}
    }

    @Override
    public boolean delete(Categorie o) {
        EntityManager em = HibernateUtil.getEntityManager();

        try {
            em.getTransaction().begin();
            em.remove(o);
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            em.getTransaction().rollback();
            return false;
        } finally { em.close(); }
    }

    @Override
    public Categorie findById(int id) {
        EntityManager em = HibernateUtil.getEntityManager();

        try{

            Categorie p = em.find(Categorie.class,id);
            return p;
        }finally {
            em.close();
        }
    }

    @Override
    public List<Categorie> findAll() {
        EntityManager em = HibernateUtil.getEntityManager();

        return em.createQuery("SELECT u FROM Categorie u", Categorie.class)
                .getResultList();
    }



}
