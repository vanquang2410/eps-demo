package com.eps_demo.domain.model.customer;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder(access = AccessLevel.PRIVATE)
public class ContactCareDetail {
  private Long id;
  private String sourceGroup;
  private String sourceName;
  private String company;
  private String showroom;

  public static ContactCareDetail create(ContactCareDetailSpec spec){
    // TODO: validation logic

    return ContactCareDetail.builder()
        .id(spec.getId())
        .sourceGroup(spec.getSourceGroup())
        .sourceName(spec.getSourceName())
        .company(spec.getCompany())
        .showroom(spec.getShowroom())
        .build();
  }

  public static ContactCareDetail toDomain(
      Long id,
      String sourceGroup,
      String sourceName,
      String company,
      String showroom
  ) {
    return ContactCareDetail.builder()
        .id(id)
        .sourceGroup(sourceGroup)
        .sourceName(sourceName)
        .company(company)
        .showroom(showroom)
        .build();
  }



}
