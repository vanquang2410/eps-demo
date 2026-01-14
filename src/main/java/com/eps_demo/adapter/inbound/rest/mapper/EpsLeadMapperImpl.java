package com.eps_demo.adapter.inbound.rest.mapper;

import com.eps_demo.application.inbound.command.EpsContactCareCommand;
import com.eps_demo.application.inbound.command.EpsLeadCommand;
import com.eps_demo.application.inbound.command.EpsMarketingDetailCommand;
import com.eps_demo.application.mapper.EpsLeadMapper;
import com.eps_demo.domain.model.customer.ContactCareDetailSpec;
import com.eps_demo.domain.model.customer.LeadSpec;
import com.eps_demo.domain.model.customer.MarketingDetailSpec;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EpsLeadMapperImpl extends EpsLeadMapper {

  @Override
  LeadSpec toSpec(EpsLeadCommand command);

  @Override
  MarketingDetailSpec toSpec(EpsMarketingDetailCommand command);

  @Override
  ContactCareDetailSpec toSpec(EpsContactCareCommand command);
}
