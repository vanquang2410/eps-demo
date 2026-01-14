package com.eps_demo.adapter.config;

import com.eps_demo.adapter.inbound.rest.mapper.EpsLeadMapperImpl;
import com.eps_demo.adapter.persistence.EpsLeadRepositoryImpl;
import com.eps_demo.adapter.persistence.JpaContactCareDetailEntityRepository;
import com.eps_demo.adapter.persistence.JpaEpsLeadRepository;
import com.eps_demo.adapter.persistence.JpaEpsMarketingDetailRepository;
import com.eps_demo.application.inbound.CreateLeadUseCase;
import com.eps_demo.application.mapper.EpsLeadMapper;
import com.eps_demo.application.usecase.CreateLeadUseCaseImpl;
import com.eps_demo.domain.repository.LeadRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AdapterConfiguration {

  @Bean
  CreateLeadUseCase createLeadUseCase (LeadRepository leadRepository, EpsLeadMapperImpl epsLeadMapper){
    return new CreateLeadUseCaseImpl(leadRepository, epsLeadMapper);
  }

  @Bean
  LeadRepository leadRepository (JpaEpsLeadRepository epsLeadRepository,
      JpaEpsMarketingDetailRepository epsMarketingDetailRepository,
      JpaContactCareDetailEntityRepository contactCareDetailEntityRepository){
    return new EpsLeadRepositoryImpl(epsLeadRepository, epsMarketingDetailRepository, contactCareDetailEntityRepository);
  }
}
