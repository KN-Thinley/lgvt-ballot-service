<<<<<<< HEAD
package com.lgvt.ballot_service.dto;

import com.lgvt.ballot_service.entity.Ballot;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BallotResponseDTO {
  private int ballotId;
  private int electionId;
  private int voterId;
  private int userId;
  private String documentUrl;
  private String email;
  private String phoneNumber;
  private String reason;
  private String embassy;
  private LocalDateTime createdAt;

  public BallotResponseDTO(Ballot ballot) {
    this.ballotId = ballot.getBallotId();
    this.electionId = ballot.getElectionId();
    this.voterId = ballot.getVoterId();
    this.userId = ballot.getUserId();
    this.email = ballot.getEmail();
    this.phoneNumber = ballot.getPhoneNumber();
    this.reason = ballot.getReason();
    this.embassy = ballot.getEmbassy();
    this.createdAt = ballot.getCreatedAt();
  }
}
=======
package com.lgvt.ballot_service.dto;

import com.lgvt.ballot_service.entity.Ballot;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BallotResponseDTO {
  private int ballotId;
  private int electionId;
  private int voterId;
  private int userId;
  private String documentUrl;
  private String email;
  private String phoneNumber;
  private String reason;
  private String embassy;
  private LocalDateTime createdAt;

  public BallotResponseDTO(Ballot ballot) {
    this.ballotId = ballot.getBallotId();
    this.electionId = ballot.getElectionId();
    this.voterId = ballot.getVoterId();
    this.userId = ballot.getUserId();
    this.documentUrl = ballot.getDocument_url();
    this.email = ballot.getEmail();
    this.phoneNumber = ballot.getPhoneNumber();
    this.reason = ballot.getReason();
    this.embassy = ballot.getEmbassy();
    this.createdAt = ballot.getCreatedAt();
  }
}
>>>>>>> 1cb4c965f8e279a98a673d4f3c78942ea3cb9064
