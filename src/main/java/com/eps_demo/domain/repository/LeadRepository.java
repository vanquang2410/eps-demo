package com.eps_demo.domain.repository;


import com.eps_demo.domain.model.customer.Lead;

public interface LeadRepository {
  void create(Lead lead);

  void update(Lead lead);

  Lead findById(Long id);

  void delete(Lead lead);
}
