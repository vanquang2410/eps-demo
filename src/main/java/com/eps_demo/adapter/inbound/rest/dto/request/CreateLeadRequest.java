package com.eps_demo.adapter.inbound.rest.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateLeadRequest {

  private String fullName;
  private String phone;
  private String email;
  private String city;

  private String source;
  private String campaign;
  private String rating;
  private String description;

  private Integer status;
}
