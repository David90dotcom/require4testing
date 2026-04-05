package de.example.require4testing.service;

import de.example.require4testing.model.*;

import javax.enterprise.context.ApplicationScoped;
import javax.persistence.*;
import javax.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class ExecutionService {
    @PersistenceContext(unitName = "RequirePU")
    private EntityManager em;

    public List<Execution> findByTestRun(Long testRunId) {
        return em.createQuery(
                "select e from Execution e where e.testRun.id = :id order by e.id desc",
                Execution.class)
                .setParameter("id", testRunId)
                .getResultList();
    }

    public List<Execution> findByTester(Long testerId) {
        return em.createQuery(
                "select e from Execution e where e.tester.id = :id order by e.id desc",
                Execution.class)
                .setParameter("id", testerId)
                .getResultList();
    }

    @Transactional
    public void assign(TestRun tr, TestCase tc, Tester tester) {
        Execution e = new Execution();
        e.setTestRun(tr);
        e.setTestCase(tc);
        e.setTester(tester);
        e.setResult(ExecutionResult.NOT_RUN);
        em.persist(e);
    }

    @Transactional
    public void update(Execution e) {
        em.merge(e);
    }

    public Execution find(Long id) {
        return em.find(Execution.class, id);
    }
}
