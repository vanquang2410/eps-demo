package com.eps_demo.domain.repository;


import com.eps_demo.domain.model.customer.Lead;

public interface LeadRepository {
  void createLead(Lead lead);
}
