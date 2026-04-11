package de.example.require4testing.web;

import de.example.require4testing.model.Requirement;
import de.example.require4testing.service.RequirementService;

import javax.enterprise.context.SessionScoped;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@SessionScoped
public class RequirementBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private RequirementService service;

    private Requirement form = new Requirement();

    // NEU: selectedRequirementId in der Session gespeichert
    private Long selectedRequirementId;

    public List<Requirement> getAll() {
        return service.findAll();
    }

    public Requirement getForm() {
        return form;
    }

    public Long getSelectedRequirementId() {
        return selectedRequirementId;
    }

    public String create() {
        service.create(form);
        resetForm();
        return "requirements?faces-redirect=true";
    }

    // NEU: speichert die ID in der Session und navigiert
    public String goToTestCases(Long requirementId) {
        this.selectedRequirementId = requirementId;
        return "testcases?faces-redirect=true";
    }

    private void resetForm() {
        form = new Requirement();
    }
}