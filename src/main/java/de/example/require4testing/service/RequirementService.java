package de.example.require4testing.service;

import de.example.require4testing.model.Requirement;

import javax.enterprise.context.ApplicationScoped;
import javax.persistence.*;
import javax.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class RequirementService {
    @PersistenceContext(unitName = "RequirePU")
    private EntityManager em;

    public List<Requirement> findAll() {
        return em.createQuery("select r from Requirement r order by r.id desc", Requirement.class)
                 .getResultList();
    }

    public Requirement find(Long id) {
        return em.find(Requirement.class, id);
    }

    @Transactional
    public void create(Requirement r) {
        em.persist(r);
    }
}
