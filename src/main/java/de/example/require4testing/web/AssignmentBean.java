package de.example.require4testing.web;

import de.example.require4testing.model.*;
import de.example.require4testing.service.*;

import javax.enterprise.context.RequestScoped;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import java.util.List;
import java.util.Map;

@Named
@RequestScoped
public class AssignmentBean {

    @Inject private TestRunService testRunService;
    @Inject private RequirementService requirementService;
    @Inject private TestCaseService testCaseService;
    @Inject private TesterService testerService;
    @Inject private ExecutionService executionService;

    private Long selectedRequirementId;
    private Long selectedTestCaseId;
    private Long selectedTesterId;

    public Long getTestRunId() {
        Map<String, String> p = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap();
        String v = p.get("testRunId");
        return v == null ? null : Long.valueOf(v);
    }

    public TestRun getTestRun() {
        Long id = getTestRunId();
        return id == null ? null : testRunService.find(id);
    }

    public List<Requirement> getRequirements() { return requirementService.findAll(); }

    public List<TestCase> getTestCasesForSelectedRequirement() {
        if (selectedRequirementId == null) return java.util.Collections.emptyList();
        return testCaseService.findByRequirement(selectedRequirementId);
    }

    public List<Tester> getTesters() { return testerService.findAll(); }

    public List<Execution> getAssignments() {
        Long tr = getTestRunId();
        return tr == null ? java.util.Collections.emptyList() : executionService.findByTestRun(tr);
    }

    public Long getSelectedRequirementId() { return selectedRequirementId; }
    public void setSelectedRequirementId(Long selectedRequirementId) { this.selectedRequirementId = selectedRequirementId; }

    public Long getSelectedTestCaseId() { return selectedTestCaseId; }
    public void setSelectedTestCaseId(Long selectedTestCaseId) { this.selectedTestCaseId = selectedTestCaseId; }

    public Long getSelectedTesterId() { return selectedTesterId; }
    public void setSelectedTesterId(Long selectedTesterId) { this.selectedTesterId = selectedTesterId; }

    public String assign() {
        TestRun tr = getTestRun();
        if (tr == null || selectedTestCaseId == null || selectedTesterId == null) {
            return "testruns?faces-redirect=true";
        }
        TestCase tc = null;
        Tester tester = null;

        // simple finds
        for (TestCase t : getTestCasesForSelectedRequirement()) {
            if (t.getId().equals(selectedTestCaseId)) { tc = t; break; }
        }
        tester = testerService.find(selectedTesterId);

        if (tc != null && tester != null) {
            executionService.assign(tr, tc, tester);
        }
        return "assignments?faces-redirect=true&testRunId=" + tr.getId();
    }
}
