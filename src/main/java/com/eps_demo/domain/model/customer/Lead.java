package com.eps_demo.domain.model.customer;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder(access = AccessLevel.PRIVATE)
public class Lead {
  private Long id;

  private String customerName;
  private String phone;
  private String email;
  private String customerType;
  private boolean hasCar;

  private ContactCareDetail care;
  private MarketingDetail marketing;


  private String note;

  public static Lead create(LeadSpec spec){
    // TODO: validation logic

    ContactCareDetail care = ContactCareDetail.create(spec.getDetail());
    MarketingDetail marketing = MarketingDetail.create(spec.getMarketing());

    return Lead.builder()
        .id(spec.getId())
        .customerName(spec.getCustomerName())
        .phone(spec.getPhone())
        .email(spec.getEmail())
        .customerType(spec.getCustomerType())
        .hasCar(spec.isHasCar())
        .note(spec.getNote())
        .care(care)
        .marketing(marketing)
        .build();
  }

  public static Lead toDomain(
      Long id,
      String customerName,
      String phone,
      String email,
      String customerType,
      boolean hasCar,
      String note,
      ContactCareDetail care,
      MarketingDetail marketing
  ) {
    return Lead.builder()
        .id(id)
        .customerName(customerName)
        .phone(phone)
        .email(email)
        .customerType(customerType)
        .hasCar(hasCar)
        .care(care)
        .marketing(marketing)
        .note(note)
        .build();
  }
}
