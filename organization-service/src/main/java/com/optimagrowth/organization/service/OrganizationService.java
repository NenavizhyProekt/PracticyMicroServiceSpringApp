package com.optimagrowth.organization.service;

import com.optimagrowth.organization.events.sourse.ActionEnum;
import com.optimagrowth.organization.events.sourse.SimpleSourceBean;
import com.optimagrowth.organization.model.Organization;
import com.optimagrowth.organization.repository.OrganizationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class OrganizationService {

    private static final Logger logger = LoggerFactory.getLogger(OrganizationService.class);

    @Autowired
    private OrganizationRepository repository;

    @Autowired
    SimpleSourceBean simpleSourceBean;

    public Organization findById(String organizationId) {
        Optional<Organization> organization = repository.findById(organizationId);
        simpleSourceBean.publishOrganizationChange(ActionEnum.GET,
                                                    organizationId);
        return (organization.isPresent()) ? organization.get() : null;
    }

    public Organization create(Organization organization) {
        organization.setId(UUID.randomUUID().toString());
        simpleSourceBean.publishOrganizationChange(ActionEnum.CREATED,
                                                    organization.getId());
        return repository.save(organization);
    }

    public void update(Organization organization) {
        repository.save(organization);
        simpleSourceBean.publishOrganizationChange(ActionEnum.UPDATED,
                                                    organization.getId());
    }

    public void delete(Organization organization) {
        repository.delete(organization);
        simpleSourceBean.publishOrganizationChange(ActionEnum.DELETED,
                                                    organization.getId());
    }
}
