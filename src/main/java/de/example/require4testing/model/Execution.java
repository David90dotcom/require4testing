package de.example.require4testing.model;

import java.io.Serializable;
import javax.persistence.*;

@Entity
@Table(
    name = "execution",
    uniqueConstraints = @UniqueConstraint(
        columnNames = {"test_run_id", "test_case_id", "tester_id"}
    )
)
public class Execution implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "test_run_id")
    private TestRun testRun;

    @ManyToOne(optional = false)
    @JoinColumn(name = "test_case_id")
    private TestCase testCase;

    @ManyToOne(optional = false)
    @JoinColumn(name = "tester_id")
    private Tester tester;

    @Enumerated(EnumType.STRING)
    private ExecutionResult result = ExecutionResult.NOT_RUN;

    @Lob
    private String comment;

    // --- Getter / Setter ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TestRun getTestRun() {
        return testRun;
    }

    public void setTestRun(TestRun testRun) {
        this.testRun = testRun;
    }

    public TestCase getTestCase() {
        return testCase;
    }

    public void setTestCase(TestCase testCase) {
        this.testCase = testCase;
    }

    public Tester getTester() {
        return tester;
    }

    public void setTester(Tester tester) {
        this.tester = tester;
    }

    public ExecutionResult getResult() {
        return result;
    }

    public void setResult(ExecutionResult result) {
        this.result = result;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}