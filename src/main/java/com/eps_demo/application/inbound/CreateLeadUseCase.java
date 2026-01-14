package com.eps_demo.application.inbound;


import com.eps_demo.application.inbound.command.EpsLeadCommand;

public interface CreateLeadUseCase {
  void create(EpsLeadCommand epsLeadCommand);

  void update(EpsLeadCommand epsLeadCommand);

  void delete(Long id);

}
