package com.eps_demo.adapter.inbound.rest;

import com.eps_demo.adapter.facade.EpsLeadFacade;
import com.eps_demo.adapter.inbound.rest.dto.request.CreateLeadRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/v1/tickets")
@RequiredArgsConstructor
public class EpsLeadController {

  private final EpsLeadFacade epsLeadFacade;

  @PostMapping
  public ResponseEntity<Boolean> create(
       @RequestBody CreateLeadRequest request) {

    return ResponseEntity.ok(epsLeadFacade.createLead(request));
  }
}
