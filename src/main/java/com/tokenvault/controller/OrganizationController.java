package com.tokenvault.controller;

import com.tokenvault.dto.OrgSummaryResponse;
import com.tokenvault.service.OrganizationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/orgs")
public class OrganizationController {

    private final OrganizationService organizationService;

    public OrganizationController(OrganizationService organizationService) {
        this.organizationService = organizationService;
    }

    @GetMapping("/{id}/summary")
    public ResponseEntity<OrgSummaryResponse> getOrganizationSummary(@PathVariable("id") String id) {
        return ResponseEntity.ok(organizationService.getOrganizationSummary(id));
    }
}