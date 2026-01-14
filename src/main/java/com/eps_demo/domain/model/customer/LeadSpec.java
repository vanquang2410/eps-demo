package com.eps_demo.domain.model.customer;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LeadSpec {
  private Long id;
  private String customerName;
  private String phone;
  private String email;
  private String customerType;
  private boolean hasCar;
  private String note;

  // Thông tin chăm sóc
  private ContactCareDetailSpec detail;

  private MarketingDetailSpec marketing;
}
