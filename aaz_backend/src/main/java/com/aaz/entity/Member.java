package com.aaz.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "members")
@Data
@NoArgsConstructor
public class Member {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "trip_id", nullable = false)
  private TripGroup tripGroup;

  @Column(name = "user_id")
  private Long userId; // Optional, if linked to a registered user

  @NotBlank
  @Size(max = 50)
  @Column(name = "display_name")
  private String displayName;

  @Column(name = "is_creator")
  private Boolean isCreator = false;

  public Member(TripGroup tripGroup, Long userId, String displayName, Boolean isCreator) {
    this.tripGroup = tripGroup;
    this.userId = userId;
    this.displayName = displayName;
    this.isCreator = isCreator;
  }
}
