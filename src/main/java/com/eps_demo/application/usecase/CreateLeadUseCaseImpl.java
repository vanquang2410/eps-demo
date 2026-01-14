package com.eps_demo.application.usecase;


import com.eps_demo.application.inbound.CreateLeadUseCase;
import com.eps_demo.application.inbound.command.EpsLeadCommand;
import com.eps_demo.application.mapper.EpsLeadMapper;
import com.eps_demo.domain.model.customer.Lead;
import com.eps_demo.domain.model.customer.LeadSpec;
import com.eps_demo.domain.repository.LeadRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CreateLeadUseCaseImpl implements CreateLeadUseCase {
  private final LeadRepository leadRepository;
  private final EpsLeadMapper epsLeadMapper;

  @Override
  public void create(EpsLeadCommand epsLeadCommand) {
    LeadSpec spec = epsLeadMapper.toSpec(epsLeadCommand);
    Lead lead = Lead.create(spec);
    leadRepository.createLead(lead);
  }
}
