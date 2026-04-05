package de.example.require4testing.web;

import de.example.require4testing.model.Execution;
import de.example.require4testing.model.ExecutionResult;
import de.example.require4testing.model.Tester;
import de.example.require4testing.service.ExecutionService;
import de.example.require4testing.service.TesterService;

import javax.enterprise.context.RequestScoped;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

@Named
@RequestScoped
public class MyTestsBean {

    @Inject private TesterService testerService;
    @Inject private ExecutionService executionService;

    private Long testerId;
    private Long executionId;
    private ExecutionResult result;
    private String comment;

    @Transactional
    public List<Tester> getTesters() { return testerService.findAll(); }

    public Long getTesterId() {
        if (testerId != null) return testerId;
        Map<String, String> p = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap();
        String v = p.get("testerId");
        return v == null ? null : Long.valueOf(v);
    }
    public void setTesterId(Long testerId) { this.testerId = testerId; }

    public List<Execution> getMyExecutions() {
        Long id = getTesterId();
        return id == null ? java.util.Collections.emptyList() : executionService.findByTester(id);
    }

    public ExecutionResult[] getResults() { return ExecutionResult.values(); }

    public Long getExecutionId() { return executionId; }
    public void setExecutionId(Long executionId) { this.executionId = executionId; }
    public ExecutionResult getResult() { return result; }
    public void setResult(ExecutionResult result) { this.result = result; }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public String saveResult() {
        if (executionId == null) return "mytests?faces-redirect=true&testerId=" + getTesterId();
        Execution e = executionService.find(executionId);
        if (e != null) {
            if (result != null) e.setResult(result);
            e.setComment(comment);
            executionService.update(e);
        }
        // reset form
        executionId = null;
        result = null;
        comment = null;
        return "mytests?faces-redirect=true&testerId=" + getTesterId();
    }
}
