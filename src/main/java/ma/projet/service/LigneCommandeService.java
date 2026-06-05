package ma.projet.service;

import javax.persistence.EntityManager;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;

import java.sql.Date;
import java.util.List;

public class LigneCommandeService implements IDao<LigneCommandeProduit> {

    @Override
    public boolean create(LigneCommandeProduit o) {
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
    public boolean update(LigneCommandeProduit o) {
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
    public boolean delete(LigneCommandeProduit o) {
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
    public LigneCommandeProduit findById(int id) {
        EntityManager em = HibernateUtil.getEntityManager();
        try{
            LigneCommandeProduit p = em.find(LigneCommandeProduit.class,id);
            return p;
        }finally {
            em.close();
        }
    }

    @Override
    public List<LigneCommandeProduit> findAll() {
        EntityManager em = HibernateUtil.getEntityManager();
        return em.createQuery("SELECT u FROM LigneCommandeProduit u", LigneCommandeProduit.class)
                .getResultList();
    }


}
