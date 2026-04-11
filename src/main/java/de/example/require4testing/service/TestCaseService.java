package de.example.require4testing.service;

import de.example.require4testing.model.TestCase;
import de.example.require4testing.persistence.JpaResources;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import java.util.List;

@ApplicationScoped
public class TestCaseService {

    @Inject
    private JpaResources jpaResources;

    public List<TestCase> findByRequirement(Long requirementId) {
        EntityManager em = jpaResources.createEntityManager();
        try {
            return em.createQuery(
                    "select t from TestCase t where t.requirement.id = :rid order by t.id desc",
                    TestCase.class)
                    .setParameter("rid", requirementId)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public TestCase find(Long id) {
        EntityManager em = jpaResources.createEntityManager();
        try {
            return em.find(TestCase.class, id);
        } finally {
            em.close();
        }
    }

    public void create(TestCase testCase) {
        EntityManager em = jpaResources.createEntityManager();
        try {
            em.getTransaction().begin();

            if (testCase.getRequirement() != null && testCase.getRequirement().getId() != null) {
                testCase.setRequirement(em.find(
                        de.example.require4testing.model.Requirement.class,
                        testCase.getRequirement().getId()
                ));
            }

            em.persist(testCase);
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