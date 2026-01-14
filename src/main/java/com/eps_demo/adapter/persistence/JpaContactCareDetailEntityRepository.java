package com.eps_demo.adapter.persistence;

import com.eps_demo.adapter.persistence.entity.EpsContactCareDetailEntity;
import com.eps_demo.adapter.persistence.entity.EpsMarketingDetailEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaContactCareDetailEntityRepository extends JpaRepository<EpsContactCareDetailEntity, Long> {
  EpsContactCareDetailEntity findFirstByLeadId(Long leadId);

}
