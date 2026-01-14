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
public class EpsContactCareCommand {
  private Long id;
  private String sourceGroup;
  private String sourceName;
  private String company;
  private String showroom;
}
