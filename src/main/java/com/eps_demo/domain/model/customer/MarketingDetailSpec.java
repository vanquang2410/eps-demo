package com.eps_demo.domain.model.customer;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MarketingDetailSpec {
  private Long id;
  private String event;
  private String campaign;
  private String promotion;

}
