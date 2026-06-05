package ma.projet.service;

import javax.persistence.EntityManager;
import ma.projet.classes.Commande;
import ma.projet.classes.Commande;
import ma.projet.classes.Commande;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;

import java.sql.Date;
import java.util.List;

public class CommandeService implements IDao<Commande> {

    @Override
    public boolean create(Commande o) {
        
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
    public boolean update(Commande o) {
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
    public boolean delete(Commande o) {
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
    public Commande findById(int id) {
        EntityManager em = HibernateUtil.getEntityManager();

        try{
            Commande p = em.find(Commande.class,id);
            return p;
        }finally {
            em.close();
        }
    }

    @Override
    public List<Commande> findAll() {
        EntityManager em = HibernateUtil.getEntityManager();

        return em.createQuery("SELECT u FROM Commande u", Commande.class)
                .getResultList();
    }



}
