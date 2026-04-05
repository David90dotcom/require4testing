package de.example.require4testing.service;

import de.example.require4testing.model.Tester;

import javax.annotation.PostConstruct;
import javax.enterprise.context.ApplicationScoped;
import javax.persistence.*;
import javax.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class TesterService {
    @PersistenceContext(unitName = "RequirePU")
    private EntityManager em;

    // Prototyp: initial ein paar Tester anlegen, falls DB leer ist
    @PostConstruct
    @Transactional
    public void initData() {
        Long cnt = em.createQuery("select count(t) from Tester t", Long.class).getSingleResult();
        if (cnt == 0) {
            Tester a = new Tester(); a.setName("Alex"); a.setRoleName("Tester");
            Tester b = new Tester(); b.setName("Sam");  b.setRoleName("Tester");
            Tester c = new Tester(); c.setName("Kim");  c.setRoleName("Testmanager");
            em.persist(a); em.persist(b); em.persist(c);
        }
    }

    @Transactional
    public List<Tester> findAll() {
        return em.createQuery("select t from Tester t order by t.id", Tester.class).getResultList();
    }

    @Transactional
    public Tester find(Long id) {
        return em.find(Tester.class, id);
    }
}
