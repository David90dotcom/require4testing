package de.example.require4testing.web;

import de.example.require4testing.model.Requirement;
import de.example.require4testing.model.TestCase;
import de.example.require4testing.service.RequirementService;
import de.example.require4testing.service.TestCaseService;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;
import java.util.List;

@Named
@RequestScoped
public class TestCaseBean {

    @Inject
    private TestCaseService testCaseService;

    @Inject
    private RequirementService requirementService;

    @Inject
    private RequirementBean requirementBean;

    private TestCase form = new TestCase();

    // Liest die ID direkt aus der Session über RequirementBean
    public Long getRequirementId() {
        return requirementBean.getSelectedRequirementId();
    }

    public Requirement getRequirement() {
        Long id = getRequirementId();
        return id == null ? null : requirementService.find(id);
    }

    public List<TestCase> getAllForRequirement() {
        Long id = getRequirementId();
        return id == null
                ? java.util.Collections.emptyList()
                : testCaseService.findByRequirement(id);
    }

    public TestCase getForm() {
        return form;
    }

    public String create() {
        Long requirementId = getRequirementId();
        if (requirementId == null) {
            return "requirements?faces-redirect=true";
        }
        Requirement managedRequirement = requirementService.find(requirementId);
        form.setRequirement(managedRequirement);
        testCaseService.create(form);
        form = new TestCase();
        return "testcases?faces-redirect=true";
    }
}