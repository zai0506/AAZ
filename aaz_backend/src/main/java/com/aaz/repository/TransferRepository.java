package com.aaz.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aaz.entity.Transfer;

@Repository
public interface TransferRepository extends JpaRepository<Transfer, Long> {
  List<Transfer> findByTripGroupId(Long tripGroupId);
}
