package de.example.require4testing.service;

import de.example.require4testing.model.Requirement;
import de.example.require4testing.persistence.JpaResources;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import java.util.List;

@ApplicationScoped
public class RequirementService {

    @Inject
    private JpaResources jpaResources;

    public List<Requirement> findAll() {
        EntityManager em = jpaResources.createEntityManager();
        try {
            return em.createQuery(
                    "select r from Requirement r order by r.id desc",
                    Requirement.class
            ).getResultList();
        } finally {
            em.close();
        }
    }

    public Requirement find(Long id) {
        EntityManager em = jpaResources.createEntityManager();
        try {
            return em.find(Requirement.class, id);
        } finally {
            em.close();
        }
    }

    public void create(Requirement requirement) {
        EntityManager em = jpaResources.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(requirement);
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