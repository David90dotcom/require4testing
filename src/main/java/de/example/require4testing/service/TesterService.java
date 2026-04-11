package de.example.require4testing.service;

import de.example.require4testing.model.Tester;
import de.example.require4testing.persistence.JpaResources;

import javax.annotation.PostConstruct;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import java.util.List;

@ApplicationScoped
public class TesterService {

    @Inject
    private JpaResources jpaResources;

    @PostConstruct
    public void initData() {
        EntityManager em = jpaResources.createEntityManager();
        try {
            Long count = em.createQuery("select count(t) from Tester t", Long.class)
                    .getSingleResult();

            if (count == 0) {
                em.getTransaction().begin();

                Tester a = new Tester();
                a.setName("Jonas Berger");
                a.setRoleName("Tester");

                Tester b = new Tester();
                b.setName("Lena Nguyen");
                b.setRoleName("Tester");

                Tester c = new Tester();
                c.setName("David Strickling");
                c.setRoleName("Testmanager");

                em.persist(a);
                em.persist(b);
                em.persist(c);

                em.getTransaction().commit();
            }
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Tester> findAll() {
        EntityManager em = jpaResources.createEntityManager();
        try {
            return em.createQuery("select t from Tester t order by t.id", Tester.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public Tester find(Long id) {
        EntityManager em = jpaResources.createEntityManager();
        try {
            return em.find(Tester.class, id);
        } finally {
            em.close();
        }
    }
}