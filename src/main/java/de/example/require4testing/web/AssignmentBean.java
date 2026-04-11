package de.example.require4testing.web;

import de.example.require4testing.model.Execution;
import de.example.require4testing.model.Requirement;
import de.example.require4testing.model.TestCase;
import de.example.require4testing.model.TestRun;
import de.example.require4testing.model.Tester;
import de.example.require4testing.service.ExecutionService;
import de.example.require4testing.service.RequirementService;
import de.example.require4testing.service.TestCaseService;
import de.example.require4testing.service.TestRunService;
import de.example.require4testing.service.TesterService;

import javax.enterprise.context.SessionScoped;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@SessionScoped
public class AssignmentBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private TestRunService testRunService;

    @Inject
    private RequirementService requirementService;

    @Inject
    private TestCaseService testCaseService;

    @Inject
    private TesterService testerService;

    @Inject
    private ExecutionService executionService;

    private Long testRunId;
    private Long selectedRequirementId;
    private Long selectedTestCaseId;
    private Long selectedTesterId;

    public String goToAssignments(Long id) {
        this.testRunId = id;
        this.selectedRequirementId = null;
        this.selectedTestCaseId = null;
        this.selectedTesterId = null;
        return "assignments?faces-redirect=true";
    }

    public Long getTestRunId() {
        return testRunId;
    }

    public void setTestRunId(Long testRunId) {
        this.testRunId = testRunId;
    }

    public TestRun getTestRun() {
        return testRunId == null ? null : testRunService.find(testRunId);
    }

    public List<Requirement> getRequirements() {
        return requirementService.findAll();
    }

    public List<TestCase> getTestCasesForSelectedRequirement() {
        if (selectedRequirementId == null) {
            return java.util.Collections.emptyList();
        }
        return testCaseService.findByRequirement(selectedRequirementId);
    }

    public List<Tester> getTesters() {
        return testerService.findAll();
    }

    public List<Execution> getAssignments() {
        return testRunId == null
                ? java.util.Collections.emptyList()
                : executionService.findByTestRun(testRunId);
    }

    public Long getSelectedRequirementId() {
        return selectedRequirementId;
    }

    public void setSelectedRequirementId(Long selectedRequirementId) {
        this.selectedRequirementId = selectedRequirementId;
    }

    public Long getSelectedTestCaseId() {
        return selectedTestCaseId;
    }

    public void setSelectedTestCaseId(Long selectedTestCaseId) {
        this.selectedTestCaseId = selectedTestCaseId;
    }

    public Long getSelectedTesterId() {
        return selectedTesterId;
    }

    public void setSelectedTesterId(Long selectedTesterId) {
        this.selectedTesterId = selectedTesterId;
    }

    public String assign() {
        if (testRunId == null || selectedTestCaseId == null || selectedTesterId == null) {
            return "assignments?faces-redirect=true";
        }

        TestRun tr = testRunService.find(testRunId);
        TestCase tc = testCaseService.find(selectedTestCaseId);
        Tester tester = testerService.find(selectedTesterId);

        if (tr != null && tc != null && tester != null) {
            executionService.assign(tr, tc, tester);
        }

        selectedRequirementId = null;
        selectedTestCaseId = null;
        selectedTesterId = null;

        return "assignments?faces-redirect=true";
    }
}