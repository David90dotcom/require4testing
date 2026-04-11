package de.example.require4testing.service;

import de.example.require4testing.model.TestRun;
import de.example.require4testing.persistence.JpaResources;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import java.util.List;

@ApplicationScoped
public class TestRunService {

    @Inject
    private JpaResources jpaResources;

    public List<TestRun> findAll() {
        EntityManager em = jpaResources.createEntityManager();
        try {
            return em.createQuery(
                    "select tr from TestRun tr order by tr.id desc",
                    TestRun.class
            ).getResultList();
        } finally {
            em.close();
        }
    }

    public TestRun find(Long id) {
        EntityManager em = jpaResources.createEntityManager();
        try {
            return em.find(TestRun.class, id);
        } finally {
            em.close();
        }
    }

    public void create(TestRun testRun) {
        EntityManager em = jpaResources.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(testRun);
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
}