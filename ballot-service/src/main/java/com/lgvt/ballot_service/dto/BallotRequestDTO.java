package com.lgvt.ballot_service.dto;

import com.lgvt.ballot_service.enums.BallotStatus;
import com.lgvt.ballot_service.enums.ApplicationType;
import lombok.Data;

@Data
public class BallotRequestDTO {
  private int electionId;
  private int voterId;
  private int userId;
  private String documentUrl;
  private BallotStatus status;
  private ApplicationType applicationType;
  private String email;
  private String phoneNumber;
  private String reason;
  private String embassy;
}
