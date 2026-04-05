package de.example.require4testing.service;

import de.example.require4testing.model.TestRun;

import javax.enterprise.context.ApplicationScoped;
import javax.persistence.*;
import javax.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class TestRunService {
    @PersistenceContext(unitName = "RequirePU")
    private EntityManager em;

    public List<TestRun> findAll() {
        return em.createQuery("select tr from TestRun tr order by tr.id desc", TestRun.class)
                 .getResultList();
    }

    public TestRun find(Long id) {
        return em.find(TestRun.class, id);
    }

    @Transactional
    public void create(TestRun tr) {
        em.persist(tr);
    }
}
