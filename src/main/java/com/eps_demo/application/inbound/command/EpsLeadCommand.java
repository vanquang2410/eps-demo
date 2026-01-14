package com.eps_demo.application.inbound.command;

import com.eps_demo.domain.model.customer.ContactCareDetailSpec;
import com.eps_demo.domain.model.customer.MarketingDetailSpec;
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
  private Long id;
  private String customerName;
  private String phone;
  private String email;
  private String customerType;
  private boolean hasCar;
  private String note;

  // Thông tin chăm sóc
  private EpsContactCareCommand care;

  private EpsMarketingDetailCommand marketing;
}
