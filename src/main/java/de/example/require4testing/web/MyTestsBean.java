package de.example.require4testing.web;

import de.example.require4testing.model.Execution;
import de.example.require4testing.model.ExecutionResult;
import de.example.require4testing.model.Tester;
import de.example.require4testing.service.ExecutionService;
import de.example.require4testing.service.TesterService;

import javax.enterprise.context.SessionScoped;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@SessionScoped
public class MyTestsBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private TesterService testerService;

    @Inject
    private ExecutionService executionService;

    private Long selectedTesterId;
    private Long selectedExecutionId;
    private ExecutionResult result;
    private String comment;

    public List<Tester> getTesters() {
        return testerService.findAll();
    }

    public Long getSelectedTesterId() {
        return selectedTesterId;
    }

    public void setSelectedTesterId(Long selectedTesterId) {
        this.selectedTesterId = selectedTesterId;
    }

    public Long getSelectedExecutionId() {
        return selectedExecutionId;
    }

    public void setSelectedExecutionId(Long selectedExecutionId) {
        this.selectedExecutionId = selectedExecutionId;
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

    public List<Execution> getMyExecutions() {
        return selectedTesterId == null
                ? java.util.Collections.emptyList()
                : executionService.findByTester(selectedTesterId);
    }

    public ExecutionResult[] getResults() {
        return ExecutionResult.values();
    }

    // Tester laden — bleibt auf derselben Seite
    public String loadTester() {
        selectedExecutionId = null;
        result = null;
        comment = null;
        return "mytests?faces-redirect=true";
    }

    public String saveResult() {
        if (selectedExecutionId == null) {
            return "mytests?faces-redirect=true";
        }

        Execution e = executionService.find(selectedExecutionId);
        if (e != null) {
            if (result != null) {
                e.setResult(result);
            }
            e.setComment(comment);
            executionService.update(e);
        }

        // Felder zurücksetzen nach dem Speichern
        selectedExecutionId = null;
        result = null;
        comment = null;

        return "mytests?faces-redirect=true";
    }
}