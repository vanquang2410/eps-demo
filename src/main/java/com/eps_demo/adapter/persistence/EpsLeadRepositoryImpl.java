package com.eps_demo.adapter.persistence;


import com.eps_demo.adapter.persistence.entity.EpsLeadEntity;
import com.eps_demo.application.mapper.EpsLeadMapper;
import com.eps_demo.domain.model.customer.Lead;
import com.eps_demo.domain.repository.LeadRepository;
import jakarta.transaction.Transactional;
import java.util.Objects;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class EpsLeadRepositoryImpl implements LeadRepository {

  private final JpaEpsLeadRepository epsLeadRepository;

  @Override
  @Transactional
  public void create(Lead lead) {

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

  @Override
  public void update(Lead lead) {
    EpsLeadEntity epsLeadEntity = epsLeadRepository.
        findById(lead.getId()).orElseThrow(() -> new IllegalArgumentException("lead không được null"));
    updateEpsLeadEntity(lead, epsLeadEntity);
    epsLeadRepository.save(epsLeadEntity);
  }

  private void updateEpsLeadEntity(Lead lead, EpsLeadEntity entity) {
    entity.setFullName(lead.getFullName());
    entity.setCampaign(lead.getCampaign());
    entity.setEmail(lead.getEmail());
    entity.setPhone(lead.getPhone());
    entity.setRating(lead.getRating());
    entity.setCity(lead.getCity());
    entity.setDescription(lead.getDescription());
    entity.setSource(lead.getSource());
    entity.setStatus(lead.getStatus());
  }

  @Override
  public Lead findById(Long id) {
    EpsLeadEntity epsLeadEntity = epsLeadRepository.findById(id).orElse(null);
    return this.toDomain(epsLeadEntity);
  }

  private Lead toDomain(EpsLeadEntity entity) {
    if (Objects.isNull(entity)) {
      return null;
    }

    return Lead.toDomain(
        entity.getId(),
        entity.getFullName(),
        entity.getCampaign(),
        entity.getPhone(),
        entity.getEmail(),
        entity.getCity(),
        entity.getSource(),
        entity.getCampaign(),
        entity.getRating(),
        entity.getStatus()
    );
  }
}
