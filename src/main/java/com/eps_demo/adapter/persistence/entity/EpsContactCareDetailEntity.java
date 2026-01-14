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
@Table(name = "eps_contact_care_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EpsContactCareDetailEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "lead_id")
  private Long leadId;

  @Column(name = "source_group", length = 100)
  private String sourceGroup;

  @Column(name = "source_name", length = 100)
  private String sourceName;

  @Column(name = "company", length = 150)
  private String company;

  @Column(name = "showroom", length = 150)
  private String showroom;
}