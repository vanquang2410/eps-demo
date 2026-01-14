package com.eps_demo.domain.model.customer;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ContactCareDetailSpec {
  private Long id;
  private String sourceGroup;
  private String sourceName;
  private String company;
  private String showroom;
}
