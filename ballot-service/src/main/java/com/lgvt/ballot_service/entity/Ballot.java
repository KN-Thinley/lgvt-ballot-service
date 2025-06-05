package com.lgvt.ballot_service.entity;

import com.lgvt.ballot_service.enums.BallotStatus;
import com.lgvt.ballot_service.enums.ApplicationType;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "Ballot")
public class Ballot {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "ballot_id")
  private int ballotId;

  @Column(name = "election_id", nullable = false)
  private int electionId;

  @Column(name = "voter_id", nullable = false)
  private int voterId;

  @Column(name = "document_url")
  private String document_url;

  @Column(name = "user_id")
  private int userId;

  @Column(name = "created_at", updatable = false)
  private LocalDateTime createdAt = LocalDateTime.now();

  @Enumerated(EnumType.STRING) // Store the enum as a String in the database
  private BallotStatus status;

  @Enumerated(EnumType.STRING)
  private ApplicationType applicationType; // Assuming you still need this

  @Column(name = "email")
  private String email;

  @Column(name = "phone_number")
  private String phoneNumber;

  @Column(name = "reason")
  private String reason;

  @Column(name = "embassy")
  private String embassy;

}