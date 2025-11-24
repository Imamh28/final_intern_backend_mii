package com.kelompok5.project.java_authentication.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "employees")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
  @Id
  private Long id;

  @Column(nullable = false, length = 150)
  private String name;

  @Column(unique = true, nullable = false)
  private String email;

  @Column(unique = true, length = 13)
  private String phone;

  @OneToOne
  @MapsId
  @JoinColumn(name = "id")
  private User user;
}