package ma.projet.service;

import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.Produit;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;

import javax.persistence.EntityManager;
import java.sql.Date;
import java.util.List;

public class ProduitService implements IDao<Produit> {

    @Override
    public boolean create(Produit o) {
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
    public boolean update(Produit o) {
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
    public boolean delete(Produit o) {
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
    public Produit findById(int id) {
        EntityManager em = HibernateUtil.getEntityManager();
        try{
            Produit p = em.find(Produit.class,id);
            return p;
        }finally {
            em.close();
        }
    }

    @Override
    public List<Produit> findAll() {
        EntityManager em = HibernateUtil.getEntityManager();

        return em.createQuery("SELECT u FROM Produit u", Produit.class)
                .getResultList();
    }


    // Produits by category
    public List<Produit> getProduitsByCategorie(Categorie cat) {
        EntityManager em = HibernateUtil.getEntityManager();
        return em.createQuery(
                        "SELECT p FROM Produit p WHERE p.categorie = :cat", Produit.class)
                .setParameter("cat", cat)
                .getResultList();
    }

    // Produits ordered between two dates
    public List<Produit> getProduitsByDateRange(Date d1, Date d2) {
        EntityManager em = HibernateUtil.getEntityManager();
        return em.createQuery(
                        "SELECT DISTINCT l.produit FROM LigneCommandeProduit l " +
                                "WHERE l.commande.date BETWEEN :d1 AND :d2", Produit.class)
                .setParameter("d1", d1).setParameter("d2", d2)
                .getResultList();
    }

    // Produits in a specific order
    public List<Object[]> getProduitsParCommande(Commande cmd) {
        EntityManager em = HibernateUtil.getEntityManager();
        return em.createQuery(
                        "SELECT l.produit.reference, l.produit.prix, l.quantite " +
                                "FROM LigneCommandeProduit l WHERE l.commande = :cmd")
                .setParameter("cmd", cmd)
                .getResultList();
    }

    // Named query — produits with prix > 100 (define on entity with @NamedQuery)
    public List<Produit> getProduitsChers() {
        EntityManager em = HibernateUtil.getEntityManager();
        return em.createNamedQuery("Produit.findByPrixSup100", Produit.class)
                .getResultList();
    }
}
