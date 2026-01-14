package com.eps_demo.adapter.facade;


import com.eps_demo.adapter.inbound.rest.dto.request.EpcLeadRequest;
import com.eps_demo.adapter.inbound.rest.dto.request.EpcLeadRequest.EpcContactCareRequest;
import com.eps_demo.adapter.inbound.rest.dto.request.EpcLeadRequest.EpsMarketingDetailRequest;
import com.eps_demo.adapter.persistence.dao.EpsLeadDao;
import com.eps_demo.application.inbound.CreateLeadUseCase;
import com.eps_demo.application.inbound.command.EpsContactCareCommand;
import com.eps_demo.application.inbound.command.EpsLeadCommand;
import com.eps_demo.application.inbound.command.EpsMarketingDetailCommand;
import com.eps_demo.domain.model.customer.ContactCareDetail;
import com.eps_demo.domain.model.customer.MarketingDetail;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class EpsLeadFacade {

  private final CreateLeadUseCase createLeadUseCase;
  private final EpsLeadDao epsLeadDao;

  public Object getLead(){
    return epsLeadDao.getLeadDao();
  }

  public Boolean createLead(EpcLeadRequest request) {
    EpsLeadCommand epsLeadCommand = convertToEpsLeadCommand(request);
    createLeadUseCase.create(epsLeadCommand);
    return Boolean.TRUE;
  }

  public Boolean updateLead(EpcLeadRequest request) {
    EpsLeadCommand epsLeadCommand = convertToEpsLeadCommand(request);
    createLeadUseCase.update(epsLeadCommand);
    return Boolean.TRUE;
  }

  public Boolean deleteLead(Long id) {
    createLeadUseCase.delete(id);
    return Boolean.TRUE;
  }

  private static EpsContactCareCommand convertToEpsContactCareCommand(
      EpcContactCareRequest request) {
    return EpsContactCareCommand.builder()
        .id(request.getId())
        .sourceGroup(request.getSourceGroup())
        .sourceName(request.getSourceName())
        .company(request.getCompany())
        .showroom(request.getShowroom())
        .build();
  }

  private static EpsMarketingDetailCommand convertToEpsMarketingDetailCommand(
      EpsMarketingDetailRequest request) {
    return EpsMarketingDetailCommand.builder()
        .id(request.getId())
        .event(request.getEvent())
        .campaign(request.getCampaign())
        .promotion(request.getPromotion())
        .build();

  }

  private static EpsLeadCommand convertToEpsLeadCommand(EpcLeadRequest request) {
    EpsContactCareCommand care = convertToEpsContactCareCommand(request.getCare());
    EpsMarketingDetailCommand marketing = convertToEpsMarketingDetailCommand(
        request.getMarketing());
    return EpsLeadCommand.builder()
        .id(request.getId())
        .customerName(request.getCustomerName())
        .phone(request.getPhone())
        .email(request.getEmail())
        .customerType(request.getCustomerType())
        .hasCar(request.isHasCar())
        .note(request.getNote())
        .care(care)
        .marketing(marketing)
        .build();
  }
}
