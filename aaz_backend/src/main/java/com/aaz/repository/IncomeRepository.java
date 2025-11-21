package com.aaz.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aaz.entity.Income;

@Repository
public interface IncomeRepository extends JpaRepository<Income, Long> {
  List<Income> findByTripGroupId(Long tripGroupId);
}
