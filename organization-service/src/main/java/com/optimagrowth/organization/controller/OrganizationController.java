package com.optimagrowth.organization.controller;


import com.optimagrowth.organization.model.Organization;
import com.optimagrowth.organization.service.OrganizationService;
import jakarta.annotation.security.RolesAllowed;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping(value="v1/organization")
public class OrganizationController {
    @Autowired
    private OrganizationService organizationService;

    @RolesAllowed({ "ADMIN", "USER" })
    @RequestMapping(value = "/{organizationId}", method = RequestMethod.GET)
    public ResponseEntity<Organization> getOrganization(@PathVariable("organizationId") String organizationId) {
        return ResponseEntity.ok(organizationService.findById(organizationId));
    }

    @RolesAllowed({ "ADMIN", "USER" })
    @RequestMapping(value = "/{organizationId}", method = RequestMethod.PUT)
    public void updateOrganization(@RequestBody Organization organization,
                                   @PathVariable("organizationId") String organizationId) {
        organizationService.update(organization);
    }

    @RolesAllowed({ "ADMIN", "USER" })
    @PostMapping
    public ResponseEntity<Organization> saveOrganization(@RequestBody Organization organization) {
        return ResponseEntity.ok(organizationService.create(organization));
    }

    @RolesAllowed({ "ADMIN" })
    @RequestMapping(value = "/{organizationId}", method = RequestMethod.DELETE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteOrganization(@RequestBody Organization organization,
                                   @PathVariable("organizationId") String organizationId) {
        organizationService.delete(organization);
    }
}
