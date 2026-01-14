package com.eps_demo.application.mapper;


import com.eps_demo.application.inbound.command.EpsLeadCommand;
import com.eps_demo.domain.model.customer.LeadSpec;

public interface EpsLeadMapper {

  LeadSpec toSpec(EpsLeadCommand command);
}
