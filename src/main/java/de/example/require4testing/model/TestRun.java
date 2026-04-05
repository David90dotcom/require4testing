package de.example.require4testing.model;

import java.io.Serializable;
import java.time.LocalDate;
import javax.persistence.*;

@Entity
public class TestRun implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;

    private LocalDate runDate;

    @Enumerated(EnumType.STRING)
    private TestRunStatus status = TestRunStatus.PLANNED;

    // getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public LocalDate getRunDate() { return runDate; }
    public void setRunDate(LocalDate runDate) { this.runDate = runDate; }
    public TestRunStatus getStatus() { return status; }
    public void setStatus(TestRunStatus status) { this.status = status; }
}
