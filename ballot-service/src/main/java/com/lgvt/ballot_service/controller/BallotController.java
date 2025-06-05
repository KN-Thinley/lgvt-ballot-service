package com.lgvt.ballot_service.controller;

import com.lgvt.ballot_service.entity.Ballot;
import com.lgvt.ballot_service.service.BallotService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/ballot")
public class BallotController {

  private final BallotService ballotService;

  public BallotController(BallotService ballotService) {
    this.ballotService = ballotService;
  }

  @PostMapping("/create")
  public ResponseEntity<Ballot> createBallot(@RequestBody Ballot ballot) {
    System.out.println("Creating ballot: " + ballot);
    Ballot created = ballotService.createBallot(ballot);
    return ResponseEntity.ok(created);
  }

  @GetMapping("/getall")
  public ResponseEntity<List<Ballot>> getAllBallots() {
    return ResponseEntity.ok(ballotService.getAllBallots());
  }

  @GetMapping("/get/{id}")
  public ResponseEntity<Ballot> getBallotById(@PathVariable int id) {
    Optional<Ballot> ballot = ballotService.getBallotById(id);
    return ballot.map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PutMapping("/update/{id}")
  public ResponseEntity<Ballot> updateBallot(@PathVariable int id, @RequestBody Ballot ballot) {
    try {
      Ballot updated = ballotService.updateBallot(id, ballot);
      return ResponseEntity.ok(updated);
    } catch (RuntimeException e) {
      return ResponseEntity.notFound().build();
    }
  }

  @DeleteMapping("/delete/{id}")
  public ResponseEntity<Void> deleteBallot(@PathVariable int id) {
    if (ballotService.checkBallotExists(id)) {
      ballotService.deleteBallot(id);
      return ResponseEntity.noContent().build();
    } else {
      return ResponseEntity.notFound().build();
    }
  }

  @GetMapping("/exists/{id}")
  public ResponseEntity<Boolean> checkBallotExists(@PathVariable int id) {
    boolean exists = ballotService.checkBallotExists(id);
    return ResponseEntity.ok(exists);
  }
}