package de.example.require4testing.web;

import de.example.require4testing.model.TestRun;
import de.example.require4testing.model.TestRunStatus;
import de.example.require4testing.service.TestRunService;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;
import java.time.LocalDate;
import java.util.List;

@Named
@RequestScoped
public class TestRunBean {

    @Inject
    private TestRunService service;

    private TestRun form;
    private String runDateInput;

    public TestRunBean() {
        resetForm();
    }

    public List<TestRun> getAll() {
        return service.findAll();
    }

    public TestRun getForm() {
        return form;
    }

    public TestRunStatus[] getStatuses() {
        return TestRunStatus.values();
    }

    public String getRunDateInput() {
        return runDateInput;
    }

    public void setRunDateInput(String runDateInput) {
        this.runDateInput = runDateInput;
    }

    public String create() {
        if (runDateInput == null || runDateInput.trim().isEmpty()) {
            form.setRunDate(LocalDate.now());
        } else {
            form.setRunDate(LocalDate.parse(runDateInput.trim()));
        }

        service.create(form);
        resetForm();

        return "testruns?faces-redirect=true";
    }

    private void resetForm() {
        form = new TestRun();
        form.setStatus(TestRunStatus.PLANNED);
        form.setRunDate(LocalDate.now());
        runDateInput = LocalDate.now().toString();
    }
}