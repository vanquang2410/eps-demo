package com.eps_demo.adapter.inbound.rest;

import com.eps_demo.adapter.facade.EpsLeadFacade;
import com.eps_demo.adapter.inbound.rest.dto.request.EpcLeadRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/v1/tickets")
@RequiredArgsConstructor
public class EpsLeadController {

  private final EpsLeadFacade epsLeadFacade;

  @GetMapping
  public ResponseEntity<?> get(
  ) {
    return ResponseEntity.ok(epsLeadFacade.getLead());
  }

  @PostMapping
  public ResponseEntity<Boolean> create(
      @RequestBody EpcLeadRequest request) {

    return ResponseEntity.ok(epsLeadFacade.createLead(request));
  }

  @PutMapping("/{id}")
  public ResponseEntity<Boolean> update(
      @RequestBody EpcLeadRequest request,
      @PathVariable Long id) {

    request.setId(id);
    return ResponseEntity.ok(epsLeadFacade.updateLead(request));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Boolean> delete(
      @PathVariable Long id) {

    return ResponseEntity.ok(epsLeadFacade.deleteLead(id));
  }

}
