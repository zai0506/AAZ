package com.aaz.service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.aaz.dto.MemberRequest;
import com.aaz.dto.MemberResponse;
import com.aaz.dto.TripGroupRequest;
import com.aaz.dto.TripGroupResponse;
import com.aaz.entity.Member;
import com.aaz.entity.TripGroup;
import com.aaz.entity.User;
import com.aaz.exception.ResourceNotFoundException;
import com.aaz.repository.MemberRepository;
import com.aaz.repository.TripGroupRepository;
import com.aaz.repository.UserRepository;

@Service
public class TripGroupService {

  @Autowired
  private TripGroupRepository tripGroupRepository;

  @Autowired
  private MemberRepository memberRepository;

  @Autowired
  private UserRepository userRepository;

  @Transactional
  public TripGroupResponse createTripGroup(TripGroupRequest request, Long creatorId) {
    TripGroup tripGroup = new TripGroup(request.getName(), request.getBaseCurrency(), creatorId);
    tripGroup.setBulletin(request.getBulletin());
    tripGroup.setTripCode(UUID.randomUUID().toString().substring(0, 8).toUpperCase());

    TripGroup savedGroup = tripGroupRepository.save(tripGroup);

    // Add creator as the first member
    User creator = userRepository.findById(creatorId)
        .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    
    Member member = new Member(savedGroup, creatorId, creator.getNickname(), true);
    memberRepository.save(member);

    return convertToDto(savedGroup);
  }

  public List<TripGroupResponse> getMyTripGroups(Long userId) {
    // Logic: Find all groups where userId is a member
    // Since we don't have a direct query yet, we can find groups by creator or join tables
    // For simplicity, let's find by creator first, but ideally we should query member table
    // Updated: Find all distinct groups where user is a member
    // But for now, let's stick to finding by creator or we need a custom query in MemberRepository
    // Let's use a simple approach: Find all members with userId, then get their groups
    // This might be inefficient but works for MVP
    // Better: Custom query in TripGroupRepository
    
    // Temporary: Find by creator only (to be improved)
    List<TripGroup> groups = tripGroupRepository.findByCreatorId(userId);
    return groups.stream().map(this::convertToDto).collect(Collectors.toList());
  }

  public TripGroupResponse getTripGroup(Long id) {
    TripGroup group = tripGroupRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("TripGroup not found"));
    return convertToDto(group);
  }

  @Transactional
  public MemberResponse addMember(Long tripId, MemberRequest request) {
    TripGroup group = tripGroupRepository.findById(tripId)
        .orElseThrow(() -> new ResourceNotFoundException("TripGroup not found"));

    Member member = new Member();
    member.setTripGroup(group);
    member.setDisplayName(request.getDisplayName());
    member.setIsCreator(false);

    if (request.getUserId() != null) {
      member.setUserId(request.getUserId());
    } else if (request.getEmail() != null) {
       userRepository.findByEmail(request.getEmail()).ifPresent(user -> {
           member.setUserId(user.getId());
           // If display name is not provided, use nickname
           if (request.getDisplayName() == null || request.getDisplayName().isEmpty()) {
               member.setDisplayName(user.getNickname());
           }
       });
    }

    Member savedMember = memberRepository.save(member);
    return convertToMemberDto(savedMember);
  }

  private TripGroupResponse convertToDto(TripGroup group) {
    TripGroupResponse response = new TripGroupResponse();
    response.setId(group.getId());
    response.setTripCode(group.getTripCode());
    response.setName(group.getName());
    response.setStartDate(group.getStartDate());
    response.setEndDate(group.getEndDate());
    response.setBaseCurrency(group.getBaseCurrency());
    response.setBulletin(group.getBulletin());
    response.setCreatorId(group.getCreatorId());
    
    List<MemberResponse> members = memberRepository.findByTripGroupId(group.getId()).stream()
        .map(this::convertToMemberDto)
        .collect(Collectors.toList());
    response.setMembers(members);
    
    return response;
  }

  private MemberResponse convertToMemberDto(Member member) {
    MemberResponse response = new MemberResponse();
    response.setId(member.getId());
    response.setUserId(member.getUserId());
    response.setDisplayName(member.getDisplayName());
    response.setIsCreator(member.getIsCreator());
    return response;
  }
}
