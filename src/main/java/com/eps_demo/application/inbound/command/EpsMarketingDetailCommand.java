package com.eps_demo.application.inbound.command;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EpsMarketingDetailCommand {
  private Long id;
  private String event;
  private String campaign;
  private String promotion;
}
