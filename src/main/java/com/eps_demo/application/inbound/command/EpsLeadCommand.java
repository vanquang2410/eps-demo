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
public class EpsLeadCommand {
  public Long id;

  public String fullName;
  public String phone;
  public String email;
  public String city;

  public String source;
  public String campaign;
  public String rating;
  public String description;

  public Integer status;
}
