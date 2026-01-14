package com.eps_demo.adapter.persistence;

import com.eps_demo.adapter.persistence.entity.EpsMarketingDetailEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaEpsMarketingDetailRepository extends JpaRepository<EpsMarketingDetailEntity, Long> {
  EpsMarketingDetailEntity findFirstByLeadId(Long leadId);
}
