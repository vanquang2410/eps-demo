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

  @Column(name = "customer_name", nullable = false, length = 255)
  private String customerName;

  @Column(name = "phone", length = 20)
  private String phone;

  @Column(name = "email", length = 255)
  private String email;

  @Column(name = "customer_type", length = 50)
  private String customerType;

  @Column(name = "has_car", nullable = false)
  private boolean hasCar;

  @Column(name = "note", length = 50)
  private String note;

}
