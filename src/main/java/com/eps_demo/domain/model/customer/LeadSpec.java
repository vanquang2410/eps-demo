package com.eps_demo.domain.model.customer;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LeadSpec {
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
