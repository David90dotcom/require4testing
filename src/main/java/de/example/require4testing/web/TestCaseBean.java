package de.example.require4testing.web;

import de.example.require4testing.model.Requirement;
import de.example.require4testing.model.TestCase;
import de.example.require4testing.service.RequirementService;
import de.example.require4testing.service.TestCaseService;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;
import javax.faces.context.FacesContext;
import java.util.List;
import java.util.Map;

@Named
@RequestScoped
public class TestCaseBean {
    @Inject
    private TestCaseService testCaseService;

    @Inject
    private RequirementService requirementService;

    private TestCase form = new TestCase();

    public Long getRequirementId() {
        Map<String, String> p = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap();
        String v = p.get("requirementId");
        return v == null ? null : Long.valueOf(v);
    }

    public Requirement getRequirement() {
        Long id = getRequirementId();
        return id == null ? null : requirementService.find(id);
    }

    public List<TestCase> getAllForRequirement() {
        Long id = getRequirementId();
        return id == null ? java.util.Collections.emptyList() : testCaseService.findByRequirement(id);
    }

    public TestCase getForm() {
        return form;
    }

    public String create() {
        Requirement r = getRequirement();
        if (r == null) return "requirements?faces-redirect=true";
        form.setRequirement(r);
        testCaseService.create(form);
        form = new TestCase();
        return "testcases?faces-redirect=true&requirementId=" + r.getId();
    }
}
