package de.example.require4testing.service;

import de.example.require4testing.model.*;

import javax.annotation.PostConstruct;
import javax.ejb.Singleton;
import javax.ejb.Startup;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.time.LocalDate;

@Startup
@Singleton
public class DemoData {

    @PersistenceContext(unitName = "RequirePU")
    private EntityManager em;

    @PostConstruct
    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public void seed() {
        System.out.println(">>> DEMODATA seed() läuft <<<");

        // Falls schon Executions existieren → nichts neu anlegen
        Long execCount = em.createQuery("select count(e) from Execution e", Long.class)
                .getSingleResult();
        if (execCount > 0) return;

        // =========================
        // Tester (divers, realistisch)
        // =========================
        Tester alex   = ensureTester("Alex Müller", "Tester");
        Tester sam    = ensureTester("Samir Yilmaz", "Tester");
        Tester anna   = ensureTester("Anna Kowalska", "Tester");
        Tester thomas = ensureTester("Thomas Becker", "Testmanager");

        // =========================
        // Requirements
        // =========================
        Requirement rLogin = ensureRequirement(
                "Login",
                "Benutzer kann sich mit gültigen Zugangsdaten anmelden"
        );

        Requirement rCreate = ensureRequirement(
                "Anforderung anlegen",
                "Neue Anforderungen können erfasst werden"
        );

        // =========================
        // TestCases
        // =========================
        TestCase tcLoginOk = ensureTestCase(
                "Login mit gültigen Daten",
                "User mit korrektem Passwort → Login erfolgreich",
                rLogin
        );

        TestCase tcLoginFail = ensureTestCase(
                "Login mit falschem Passwort",
                "Login schlägt fehl",
                rLogin
        );

        TestCase tcCreateReq = ensureTestCase(
                "Requirement anlegen",
                "Neue Anforderung wird gespeichert",
                rCreate
        );

        // =========================
        // TestRuns
        // =========================
        TestRun sprint1 = ensureTestRun(
                "Sprint 1 – Smoke Test",
                LocalDate.now().minusDays(3),
                TestRunStatus.PLANNED
        );

        TestRun sprint2 = ensureTestRun(
                "Sprint 2 – Funktionstest",
                LocalDate.now(),
                TestRunStatus.PLANNED
        );

        // =========================
        // Executions (Zuweisungen)
        // =========================
        createExecution(alex, sprint1, tcLoginOk, ExecutionResult.NOT_RUN);
        createExecution(alex, sprint1, tcLoginFail, ExecutionResult.NOT_RUN);

        createExecution(sam, sprint1, tcLoginOk, ExecutionResult.PASS);
        createExecution(sam, sprint2, tcCreateReq, ExecutionResult.NOT_RUN);

        createExecution(anna, sprint2, tcLoginFail, ExecutionResult.FAIL);
        createExecution(anna, sprint2, tcCreateReq, ExecutionResult.NOT_RUN);


        // Testmanager sieht Tests, führt aber keine aus (realistisch)
    }

    // =====================================================
    // Helper-Methoden (ensure / create)
    // =====================================================

    private Tester ensureTester(String name, String role) {
        return em.createQuery(
                        "select t from Tester t where t.name = :n", Tester.class)
                .setParameter("n", name)
                .getResultStream()
                .findFirst()
                .orElseGet(() -> {
                    Tester t = new Tester();
                    t.setName(name);
                    t.setRoleName(role);
                    em.persist(t);
                    return t;
                });
    }

    private Requirement ensureRequirement(String title, String desc) {
        return em.createQuery(
                        "select r from Requirement r where r.title = :t", Requirement.class)
                .setParameter("t", title)
                .getResultStream()
                .findFirst()
                .orElseGet(() -> {
                    Requirement r = new Requirement();
                    r.setTitle(title);
                    r.setDescription(desc);
                    em.persist(r);
                    return r;
                });
    }

    private TestCase ensureTestCase(String title, String desc, Requirement req) {
        return em.createQuery(
                        "select tc from TestCase tc where tc.title = :t", TestCase.class)
                .setParameter("t", title)
                .getResultStream()
                .findFirst()
                .orElseGet(() -> {
                    TestCase tc = new TestCase();
                    tc.setTitle(title);
                    tc.setDescription(desc);
                    tc.setRequirement(req);
                    em.persist(tc);
                    return tc;
                });
    }

    private TestRun ensureTestRun(String name, LocalDate date, TestRunStatus status) {
        return em.createQuery(
                        "select tr from TestRun tr where tr.name = :n", TestRun.class)
                .setParameter("n", name)
                .getResultStream()
                .findFirst()
                .orElseGet(() -> {
                    TestRun tr = new TestRun();
                    tr.setName(name);
                    tr.setRunDate(date);
                    tr.setStatus(status);
                    em.persist(tr);
                    return tr;
                });
    }

    private void createExecution(
            Tester tester,
            TestRun run,
            TestCase tc,
            ExecutionResult result
    ) {
        Execution e = new Execution();
        e.setTester(tester);
        e.setTestRun(run);
        e.setTestCase(tc);
        e.setResult(result);
        em.persist(e);
    }
}
