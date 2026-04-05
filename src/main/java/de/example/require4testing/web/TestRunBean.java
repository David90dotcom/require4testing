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

    private TestRun form = new TestRun();

    public TestRunBean() {
        form.setRunDate(LocalDate.now());
        form.setStatus(TestRunStatus.PLANNED);
    }

    public List<TestRun> getAll() { return service.findAll(); }
    public TestRun getForm() { return form; }
    public TestRunStatus[] getStatuses() { return TestRunStatus.values(); }

    public String create() {
        service.create(form);
        form = new TestRun();
        form.setRunDate(LocalDate.now());
        form.setStatus(TestRunStatus.PLANNED);
        return "testruns?faces-redirect=true";
    }
}
