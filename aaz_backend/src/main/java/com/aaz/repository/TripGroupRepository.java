package com.aaz.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aaz.entity.TripGroup;

@Repository
public interface TripGroupRepository extends JpaRepository<TripGroup, Long> {
  Optional<TripGroup> findByTripCode(String tripCode);
  List<TripGroup> findByCreatorId(Long creatorId);
  // We might need a query to find groups by member userId later
}
