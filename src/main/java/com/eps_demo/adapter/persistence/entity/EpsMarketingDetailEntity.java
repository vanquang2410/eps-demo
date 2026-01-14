package com.eps_demo.adapter.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "eps_marketing_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EpsMarketingDetailEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "lead_id")
  private Long leadId;

  @Column(name = "event", length = 150)
  private String event;

  @Column(name = "campaign", length = 150)
  private String campaign;

  @Column(name = "promotion", length = 150)
  private String promotion;
}
