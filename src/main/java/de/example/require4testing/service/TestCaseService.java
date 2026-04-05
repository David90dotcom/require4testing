package de.example.require4testing.service;

import de.example.require4testing.model.*;

import javax.enterprise.context.ApplicationScoped;
import javax.persistence.*;
import javax.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class TestCaseService {
    @PersistenceContext(unitName = "RequirePU")
    private EntityManager em;

    public List<TestCase> findByRequirement(Long requirementId) {
        return em.createQuery(
                "select t from TestCase t where t.requirement.id = :rid order by t.id desc",
                TestCase.class)
                .setParameter("rid", requirementId)
                .getResultList();
    }

    @Transactional
    public void create(TestCase tc) {
        em.persist(tc);
    }
}
