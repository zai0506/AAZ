package com.aaz.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aaz.entity.Member;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
  List<Member> findByTripGroupId(Long tripGroupId);
  Optional<Member> findByTripGroupIdAndUserId(Long tripGroupId, Long userId);
}
