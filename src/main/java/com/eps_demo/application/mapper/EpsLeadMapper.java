package com.eps_demo.application.mapper;


import com.eps_demo.application.inbound.command.EpsContactCareCommand;
import com.eps_demo.application.inbound.command.EpsLeadCommand;
import com.eps_demo.application.inbound.command.EpsMarketingDetailCommand;
import com.eps_demo.domain.model.customer.ContactCareDetailSpec;
import com.eps_demo.domain.model.customer.LeadSpec;
import com.eps_demo.domain.model.customer.MarketingDetailSpec;

public interface EpsLeadMapper {

  LeadSpec toSpec(EpsLeadCommand command);

  MarketingDetailSpec toSpec(EpsMarketingDetailCommand command);

  ContactCareDetailSpec toSpec(EpsContactCareCommand command);
}
