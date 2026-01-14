package com.eps_demo.domain.model.customer;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder(access = AccessLevel.PRIVATE)
public class MarketingDetail {
  private Long id;
  private String event;
  private String campaign;
  private String promotion;

  public static MarketingDetail create(MarketingDetailSpec spec){
    // TODO: validation logic

    return MarketingDetail.builder()
        .id(spec.getId())
        .event(spec.getEvent())
        .campaign(spec.getCampaign())
        .promotion(spec.getPromotion())
        .build();
  }

  public static MarketingDetail toDomain(
      Long id,
      String event,
      String campaign,
      String promotion
  ) {
    return MarketingDetail.builder()
        .id(id)
        .event(event)
        .campaign(campaign)
        .promotion(promotion)
        .build();
  }

}
