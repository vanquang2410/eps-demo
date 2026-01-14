package com.eps_demo.adapter.persistence;


import com.eps_demo.adapter.persistence.entity.EpsContactCareDetailEntity;
import com.eps_demo.adapter.persistence.entity.EpsLeadEntity;
import com.eps_demo.adapter.persistence.entity.EpsMarketingDetailEntity;
import com.eps_demo.application.mapper.EpsLeadMapper;
import com.eps_demo.domain.model.customer.ContactCareDetail;
import com.eps_demo.domain.model.customer.Lead;
import com.eps_demo.domain.model.customer.MarketingDetail;
import com.eps_demo.domain.repository.LeadRepository;
import jakarta.transaction.Transactional;
import java.util.Objects;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class EpsLeadRepositoryImpl implements LeadRepository {

  private final JpaEpsLeadRepository epsLeadRepository;
  private final JpaEpsMarketingDetailRepository epsMarketingDetailRepository;
  private final JpaContactCareDetailEntityRepository contactCareDetailEntityRepository;

  @Override
  @Transactional
  public void create(Lead lead) {

    // create lead
    EpsLeadEntity epsLeadEntity = EpsLeadEntity.builder()
        .id(lead.getId())
        .customerName(lead.getCustomerName())
        .phone(lead.getPhone())
        .email(lead.getEmail())
        .customerType(lead.getCustomerType())
        .hasCar(lead.isHasCar())
        .note(lead.getNote())
        .build();
    epsLeadRepository.save(epsLeadEntity);

    if (Objects.nonNull(lead.getMarketing())){
      MarketingDetail marketing = lead.getMarketing();
      // create
      EpsMarketingDetailEntity marketingDetailEntity = EpsMarketingDetailEntity.builder()
          .id(marketing.getId())
          .leadId(epsLeadEntity.getId())
          .event(marketing.getEvent())
          .campaign(marketing.getCampaign())
          .promotion(marketing.getPromotion())
          .build();
      epsMarketingDetailRepository.save(marketingDetailEntity);
    }
    
    if (Objects.nonNull(lead.getCare())){
      ContactCareDetail care = lead.getCare();
      //create
      EpsContactCareDetailEntity contactCareDetailEntity = EpsContactCareDetailEntity.builder()
          .id(care.getId())
          .sourceGroup(care.getSourceGroup())
          .sourceName(care.getSourceName())
          .company(care.getCompany())
          .showroom(care.getShowroom())
          .build();
      contactCareDetailEntityRepository.save(contactCareDetailEntity);
    }
  }

  @Override
  public void update(Lead lead) {
    EpsLeadEntity epsLeadEntity = epsLeadRepository.
        findById(lead.getId())
        .orElseThrow(() -> new IllegalArgumentException("lead không được null"));
    EpsMarketingDetailEntity epsMarketingDetail = epsMarketingDetailRepository.findFirstByLeadId(
        lead.getId());
    EpsContactCareDetailEntity epsContactCareDetailEntity = contactCareDetailEntityRepository.findFirstByLeadId(
        lead.getId());
    updateEntities(lead, epsLeadEntity, epsContactCareDetailEntity, epsMarketingDetail);
    epsLeadRepository.save(epsLeadEntity);
  }

  public void updateEntities(
      Lead lead,
      EpsLeadEntity leadEntity,
      EpsContactCareDetailEntity careEntity,
      EpsMarketingDetailEntity marketingEntity
  ) {
    // 1. update lead entity
    updateLeadEntity(lead, leadEntity);

    // 2. update contact care detail
    updateCareEntity(lead, careEntity);

    // 3. update marketing detail
    updateMarketingEntity(lead, marketingEntity);
  }


  private void updateLeadEntity(Lead lead, EpsLeadEntity entity) {
    entity.setCustomerName(lead.getCustomerName());
    entity.setPhone(lead.getPhone());
    entity.setEmail(lead.getEmail());
    entity.setCustomerType(lead.getCustomerType());
    entity.setHasCar(lead.isHasCar());
    entity.setNote(lead.getNote());
  }


  private void updateCareEntity(
      Lead lead,
      EpsContactCareDetailEntity entity
  ) {
    ContactCareDetail care = lead.getCare();
    if (Objects.isNull(care) && Objects.isNull(entity)) {
      return;
    } else if (Objects.nonNull(entity) && Objects.isNull(care)) {
      contactCareDetailEntityRepository.delete(entity);
    }

    entity.setSourceGroup(care.getSourceGroup());
    entity.setSourceName(care.getSourceName());
    entity.setCompany(care.getCompany());
    entity.setShowroom(care.getShowroom());
    contactCareDetailEntityRepository.save(entity);
  }


  private void updateMarketingEntity(
      Lead lead,
      EpsMarketingDetailEntity entity
  ) {
    MarketingDetail marketing = lead.getMarketing();
    if (Objects.isNull(marketing) && Objects.isNull(entity)) {
      return;
    } else if (Objects.nonNull(entity) && Objects.isNull(marketing)) {
      epsMarketingDetailRepository.delete(entity);
    }

    if (entity.getId() == null) {
      entity.setLeadId(lead.getId());
    }

    entity.setEvent(marketing.getEvent());
    entity.setCampaign(marketing.getCampaign());
    entity.setPromotion(marketing.getPromotion());
    epsMarketingDetailRepository.save(entity);
  }


  @Override
  public Lead findById(Long id) {
    EpsLeadEntity epsLeadEntity = epsLeadRepository.findById(id).orElse(null);
    if (Objects.isNull(epsLeadEntity)) return null;
    EpsMarketingDetailEntity epsMarketingDetail = epsMarketingDetailRepository.findFirstByLeadId(id);
    EpsContactCareDetailEntity epsContactCareDetailEntity = contactCareDetailEntityRepository.findFirstByLeadId(id);
    return this.toDomain(epsLeadEntity, epsMarketingDetail, epsContactCareDetailEntity);
  }

  @Override
  public void delete(Lead lead) {
    EpsLeadEntity epsLeadEntity = epsLeadRepository.findById(lead.getId()).orElse(null);
    if (Objects.isNull(epsLeadEntity)) return;
    EpsMarketingDetailEntity epsMarketingDetail = epsMarketingDetailRepository.findFirstByLeadId(
        lead.getId());
    EpsContactCareDetailEntity epsContactCareDetailEntity = contactCareDetailEntityRepository.findFirstByLeadId(
        lead.getId());

    epsLeadRepository.delete(epsLeadEntity);

    if (Objects.nonNull(epsMarketingDetail)){
      epsMarketingDetailRepository.delete(epsMarketingDetail);
    }

    if (Objects.nonNull(epsContactCareDetailEntity)){
      contactCareDetailEntityRepository.delete(epsContactCareDetailEntity);
    }

  }

  private Lead toDomain(EpsLeadEntity entity, EpsMarketingDetailEntity epsMarketingDetail, EpsContactCareDetailEntity epsContactCareDetailEntity) {
    if (Objects.isNull(entity)) {
      return null;
    }

    MarketingDetail marketingDetail =  MarketingDetail.toDomain(
        epsMarketingDetail.getId(),
        epsMarketingDetail.getEvent(),
        epsMarketingDetail.getCampaign(),
        epsMarketingDetail.getPromotion()
    );

    ContactCareDetail careDetail = ContactCareDetail.toDomain(
        epsContactCareDetailEntity.getId(),
        epsContactCareDetailEntity.getSourceGroup(),
        epsContactCareDetailEntity.getSourceName(),
        epsContactCareDetailEntity.getCompany(),
        epsContactCareDetailEntity.getShowroom()
    );

    return Lead.toDomain(
        entity.getId(),
        entity.getCustomerName(),
        entity.getPhone(),
        entity.getEmail(),
        entity.getCustomerType(),
        entity.isHasCar(),
        entity.getNote(),
        careDetail,
        marketingDetail
    );
  }
}
