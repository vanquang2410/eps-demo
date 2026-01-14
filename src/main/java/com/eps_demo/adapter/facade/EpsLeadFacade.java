package com.eps_demo.adapter.facade;


import com.eps_demo.adapter.inbound.rest.dto.request.EpcLeadRequest;
import com.eps_demo.application.inbound.CreateLeadUseCase;
import com.eps_demo.application.inbound.command.EpsLeadCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class EpsLeadFacade {

  private final CreateLeadUseCase createLeadUseCase;

  public Boolean createLead(EpcLeadRequest request){
    EpsLeadCommand epsLeadCommand = convertToPoolStepCommand(request);
    createLeadUseCase.create(epsLeadCommand);
    return Boolean.TRUE;
  }

  public Boolean updateLead(EpcLeadRequest request){
    EpsLeadCommand epsLeadCommand = convertToPoolStepCommand(request);
    createLeadUseCase.update(epsLeadCommand);
    return Boolean.TRUE;
  }

  private static EpsLeadCommand convertToPoolStepCommand(EpcLeadRequest request) {
    return EpsLeadCommand.builder()
        .fullName(request.getFullName())
        .phone(request.getPhone())
        .email(request.getEmail())
        .city(request.getCity())
        .source(request.getSource())
        .campaign(request.getCampaign())
        .rating(request.getRating())
        .description(request.getDescription())
        .status(request.getStatus())
        .build();
  }
}
