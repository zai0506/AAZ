package com.aaz.dto;

import lombok.Data;

@Data
public class JwtResponse {
  private String token;
  private String type = "Bearer";
  private Long id;
  private String nickname;
  private String email;

  public JwtResponse(String accessToken, Long id, String nickname, String email) {
    this.token = accessToken;
    this.id = id;
    this.nickname = nickname;
    this.email = email;
  }
}
