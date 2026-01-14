package com.eps_demo.domain.model.customer;

import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder(access = AccessLevel.PRIVATE)
public class Lead {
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

  public static Lead create(LeadSpec spec){
    // TODO: validation logic

    return Lead.builder()
        .id(spec.getId())
        .fullName(spec.getFullName())
        .phone(spec.getPhone())
        .city(spec.getCity())
        .source(spec.getSource())
        .campaign(spec.getCampaign())
        .rating(spec.getRating())
        .description(spec.getDescription())
        .status(spec.getStatus())
        .build();
  }

  public static Lead toDomain(Long id, String fullName, String phone, String email, String city,
      String source,
      String campaign, String rating, String description, Integer status) {

    return Lead.builder()
        .id(id)
        .fullName(fullName)
        .phone(phone)
        .city(city)
        .source(source)
        .campaign(campaign)
        .email(email)
        .rating(rating)
        .description(description)
        .status(status)
        .build();
  }
}
