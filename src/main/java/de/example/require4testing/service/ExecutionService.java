package de.example.require4testing.service;

import de.example.require4testing.model.Execution;
import de.example.require4testing.model.ExecutionResult;
import de.example.require4testing.model.TestCase;
import de.example.require4testing.model.TestRun;
import de.example.require4testing.model.Tester;
import de.example.require4testing.persistence.JpaResources;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import java.util.List;

@ApplicationScoped
public class ExecutionService {

    @Inject
    private JpaResources jpaResources;

    public List<Execution> findByTestRun(Long testRunId) {
        EntityManager em = jpaResources.createEntityManager();
        try {
            return em.createQuery(
                    "select e from Execution e where e.testRun.id = :id order by e.id desc",
                    Execution.class)
                    .setParameter("id", testRunId)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public List<Execution> findByTester(Long testerId) {
        EntityManager em = jpaResources.createEntityManager();
        try {
            return em.createQuery(
                    "select e from Execution e where e.tester.id = :id order by e.id desc",
                    Execution.class)
                    .setParameter("id", testerId)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public void assign(TestRun tr, TestCase tc, Tester tester) {
        EntityManager em = jpaResources.createEntityManager();
        try {
            em.getTransaction().begin();
            Execution e = new Execution();
            e.setTestRun(em.find(TestRun.class, tr.getId()));
            e.setTestCase(em.find(TestCase.class, tc.getId()));
            e.setTester(em.find(Tester.class, tester.getId()));
            e.setResult(ExecutionResult.NOT_RUN);
            em.persist(e);
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public void update(Execution e) {
        EntityManager em = jpaResources.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(e);
            em.getTransaction().commit();
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    public Execution find(Long id) {
        EntityManager em = jpaResources.createEntityManager();
        try {
            return em.find(Execution.class, id);
        } finally {
            em.close();
        }
    }
}