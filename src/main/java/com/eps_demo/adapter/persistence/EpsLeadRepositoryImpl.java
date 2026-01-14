package com.eps_demo.adapter.persistence;


import com.eps_demo.adapter.persistence.entity.EpsLeadEntity;
import com.eps_demo.domain.model.customer.Lead;
import com.eps_demo.domain.repository.LeadRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class EpsLeadRepositoryImpl implements LeadRepository {

  private final JpaEpsLeadRepository epsLeadRepository;

  @Override
  @Transactional
  public void createLead(Lead lead) {

    // create lead
    EpsLeadEntity epsLeadEntity = EpsLeadEntity.builder()
        .id(lead.getId())
        .fullName(lead.getFullName())
        .phone(lead.getPhone())
        .email(lead.getEmail())
        .city(lead.getCity())
        .source(lead.getSource())
        .campaign(lead.getCampaign())
        .rating(lead.getRating())
        .description(lead.getDescription())
        .status(lead.getStatus())
        .build();
    epsLeadRepository.save(epsLeadEntity);
  }
}
