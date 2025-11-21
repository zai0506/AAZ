package com.aaz.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aaz.dto.MemberRequest;
import com.aaz.dto.MemberResponse;
import com.aaz.dto.TripGroupRequest;
import com.aaz.dto.TripGroupResponse;
import com.aaz.security.services.UserDetailsImpl;
import com.aaz.service.TripGroupService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/trips")
public class TripGroupController {

  @Autowired
  private TripGroupService tripGroupService;

  @PostMapping
  public ResponseEntity<TripGroupResponse> createTripGroup(@Valid @RequestBody TripGroupRequest request) {
    UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    TripGroupResponse response = tripGroupService.createTripGroup(request, userDetails.getId());
    return ResponseEntity.ok(response);
  }

  @GetMapping
  public ResponseEntity<List<TripGroupResponse>> getMyTripGroups() {
    UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    List<TripGroupResponse> response = tripGroupService.getMyTripGroups(userDetails.getId());
    return ResponseEntity.ok(response);
  }

  @GetMapping("/{id}")
  public ResponseEntity<TripGroupResponse> getTripGroup(@PathVariable Long id) {
    TripGroupResponse response = tripGroupService.getTripGroup(id);
    return ResponseEntity.ok(response);
  }

  @PostMapping("/{id}/members")
  public ResponseEntity<MemberResponse> addMember(@PathVariable Long id, @Valid @RequestBody MemberRequest request) {
    MemberResponse response = tripGroupService.addMember(id, request);
    return ResponseEntity.ok(response);
  }
}
