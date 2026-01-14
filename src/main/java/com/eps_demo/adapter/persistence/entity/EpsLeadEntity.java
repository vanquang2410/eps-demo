package com.eps_demo.adapter.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "eps_leads")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
  public class EpsLeadEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "full_name", nullable = false, length = 255)
  private String fullName;

  @Column(name = "phone", length = 20)
  private String phone;

  @Column(name = "email", length = 255)
  private String email;

  @Column(name = "city", length = 100)
  private String city;

  @Column(name = "source", length = 100)
  private String source;

  @Column(name = "campaign", length = 100)
  private String campaign;

  @Column(name = "rating", length = 50)
  private String rating;

  @Column(name = "description", columnDefinition = "TEXT")
  private String description;

  @Column(name = "status")
  private Integer status;
}
