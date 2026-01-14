package com.eps_demo.adapter.inbound.rest.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EpcLeadRequest {

  @JsonIgnore
  private Long id;
  private String customerName;
  private String phone;
  private String email;
  private String customerType;
  private boolean hasCar;
  private String note;
  private EpcContactCareRequest care;
  private EpsMarketingDetailRequest marketing;

  @Getter
  @Setter
  public static class EpcContactCareRequest{
    @JsonIgnore
    private Long id;
    private String sourceGroup;
    private String sourceName;
    private String company;
    private String showroom;
  }

  @Getter
  @Setter
  public static class EpsMarketingDetailRequest{
    @JsonIgnore
    private Long id;
    private String event;
    private String campaign;
    private String promotion;
  }
}
