package de.example.require4testing.web;

import de.example.require4testing.model.Requirement;
import de.example.require4testing.service.RequirementService;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;
import java.util.List;

@Named
@RequestScoped
public class RequirementBean {
    @Inject
    private RequirementService service;

    private Requirement form = new Requirement();

    public List<Requirement> getAll() {
        return service.findAll();
    }

    public Requirement getForm() {
        return form;
    }

    public String create() {
        service.create(form);
        form = new Requirement();
        return "requirements?faces-redirect=true";
    }
}
