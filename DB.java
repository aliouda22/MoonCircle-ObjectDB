package moon_circle;

import java.util.*;
import javax.persistence.*;

/** All database operations: CRUD + Queries. */
public class DB {

    private static final String DB_PATH = "moon_circle.odb";

    private static EntityManagerFactory emf() {
        return Persistence.createEntityManagerFactory(DB_PATH);
    }

    // ===================== CREATE =====================

    public static void addGame(Game g) {
        persist(g);
    }

    public static void addCustomer(Customer c) {
        persist(c);
    }

    public static void addOrder(int customerId, int gameId, int quantity) {
        EntityManagerFactory emf = emf();
        EntityManager em = emf.createEntityManager();
        try {
            Customer c = em.find(Customer.class, customerId);
            Game g = em.find(Game.class, gameId);
            if (c == null || g == null) {
                System.out.println("ERROR: customer or game not found.");
                return;
            }
            if (g.getStock() < quantity) {
                System.out.println("ERROR: not enough stock for " + g.getName());
                return;
            }
            em.getTransaction().begin();
            g.setStock(g.getStock() - quantity);       // reduce stock
            em.persist(new GameOrder(c, g, quantity));
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }

    private static void persist(Object obj) {
        EntityManagerFactory emf = emf();
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(obj);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }

    // ===================== RETRIEVE =====================

    public static Game getGameById(int id) {
        return findById(Game.class, id);
    }

    public static Customer getCustomerById(int id) {
        return findById(Customer.class, id);
    }

    public static GameOrder getOrderById(int id) {
        return findById(GameOrder.class, id);
    }

    private static <T> T findById(Class<T> type, int id) {
        EntityManagerFactory emf = emf();
        EntityManager em = emf.createEntityManager();
        T result = em.find(type, id);
        em.close();
        emf.close();
        return result;
    }

    // ===================== UPDATE =====================

    public static void updateGame(int id, Double newPrice, Integer newStock) {
        EntityManagerFactory emf = emf();
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Game g = em.find(Game.class, id);
            if (g != null) {
                if (newPrice != null) g.setPrice(newPrice);
                if (newStock != null) g.setStock(newStock);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }

    public static void updateCustomer(int id, String newName, String newEmail, String newCity) {
        EntityManagerFactory emf = emf();
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Customer c = em.find(Customer.class, id);
            if (c != null) {
                if (newName != null) c.setName(newName);
                if (newEmail != null) c.setEmail(newEmail);
                if (newCity != null) c.setCity(newCity);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }

    public static void updateOrderQuantity(int id, int newQuantity) {
        EntityManagerFactory emf = emf();
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            GameOrder o = em.find(GameOrder.class, id);
            if (o != null) {
                o.setQuantity(newQuantity);
                o.setTotalPrice(o.getGame().getPrice() * newQuantity);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }

    // ===================== DELETE =====================

    public static void deleteGame(int id) {
        delete(Game.class, id);
    }

    public static void deleteCustomer(int id) {
        delete(Customer.class, id);
    }

    public static void deleteOrder(int id) {
        delete(GameOrder.class, id);
    }

    private static <T> void delete(Class<T> type, int id) {
        EntityManagerFactory emf = emf();
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            T obj = em.find(type, id);
            if (obj != null) {
                em.remove(obj);
                System.out.println("SUCCESS: " + type.getSimpleName() + " " + id + " deleted.");
            } else {
                System.out.println("ERROR: no " + type.getSimpleName() + " with id " + id);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }

    // ===================== QUERIES (JPQL) =====================

    // 1. Named query: all games
    public static List<Game> getAllGames() {
        EntityManagerFactory emf = emf();
        EntityManager em = emf.createEntityManager();
        List<Game> list = em.createNamedQuery("Game.findAll", Game.class).getResultList();
        em.close();
        emf.close();
        return list;
    }

    // 2. TypedQuery with named parameter: games cheaper than a price
    public static List<Game> getGamesCheaperThan(double maxPrice) {
        EntityManagerFactory emf = emf();
        EntityManager em = emf.createEntityManager();
        TypedQuery<Game> q = em.createQuery(
                "SELECT g FROM Game g WHERE g.price < :maxPrice ORDER BY g.price", Game.class);
        List<Game> list = q.setParameter("maxPrice", maxPrice).getResultList();
        em.close();
        emf.close();
        return list;
    }

    // 3. Query with condition on relationship: orders of one customer
    public static List<GameOrder> getOrdersOfCustomer(int customerId) {
        EntityManagerFactory emf = emf();
        EntityManager em = emf.createEntityManager();
        TypedQuery<GameOrder> q = em.createQuery(
                "SELECT o FROM GameOrder o WHERE o.customer.id = :cid", GameOrder.class);
        List<GameOrder> list = q.setParameter("cid", customerId).getResultList();
        em.close();
        emf.close();
        return list;
    }

    // 4. Untyped Query (needs casting): customers in a city
    public static List<Customer> getCustomersByCity(String city) {
        EntityManagerFactory emf = emf();
        EntityManager em = emf.createEntityManager();
        Query q = em.createQuery("SELECT c FROM Customer c WHERE c.city = :city");
        q.setParameter("city", city);
        List<Customer> result = new ArrayList<>();
        for (Object o : q.getResultList()) {
            result.add((Customer) o);
        }
        em.close();
        emf.close();
        return result;
    }

    // 5. Aggregate queries: COUNT, SUM, AVG, MAX
    public static long countCustomers() {
        return aggregate("SELECT COUNT(c) FROM Customer c", Long.class);
    }

    public static double totalRevenue() {
        Double v = aggregate("SELECT SUM(o.totalPrice) FROM GameOrder o", Double.class);
        return v == null ? 0 : v;
    }

    public static double averageGamePrice() {
        return aggregate("SELECT AVG(g.price) FROM Game g", Double.class);
    }

    public static double maxGamePrice() {
        return aggregate("SELECT MAX(g.price) FROM Game g", Double.class);
    }

    private static <T> T aggregate(String jpql, Class<T> type) {
        EntityManagerFactory emf = emf();
        EntityManager em = emf.createEntityManager();
        T result = em.createQuery(jpql, type).getSingleResult();
        em.close();
        emf.close();
        return result;
    }
}
