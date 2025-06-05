package com.lgvt.ballot_service.exception;

public class BallotNotFoundException extends RuntimeException {
  public BallotNotFoundException(String message) {
    super(message);
  }
}
