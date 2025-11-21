package com.aaz.entity;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "trip_groups", 
    uniqueConstraints = { 
      @UniqueConstraint(columnNames = "trip_code") 
    })
@Data
@NoArgsConstructor
public class TripGroup {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank
  @Size(max = 10)
  private String tripCode; // Unique code for joining? Or just internal ID

  @NotBlank
  @Size(max = 100)
  private String name;

  @Column(name = "start_date", nullable = true)
  private LocalDate startDate;

  @Column(name = "end_date", nullable = true)
  private LocalDate endDate;

  @NotBlank
  @Size(max = 3)
  @Column(name = "base_currency")
  private String baseCurrency = "TWD";

  @Column(name = "creator_id")
  private Long creatorId;
  
  @Column(columnDefinition = "TEXT")
  private String bulletin;

  @OneToMany(mappedBy = "tripGroup", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<Member> members = new HashSet<>();

  public TripGroup(String name, String baseCurrency, Long creatorId) {
    this.name = name;
    this.baseCurrency = baseCurrency;
    this.creatorId = creatorId;
  }
}
