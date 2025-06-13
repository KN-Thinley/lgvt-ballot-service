<<<<<<< HEAD
package com.lgvt.ballot_service.controller;

import com.lgvt.ballot_service.client.ElectionClient;
import com.lgvt.ballot_service.client.UserClient;
import com.lgvt.ballot_service.entity.Ballot;
import com.lgvt.ballot_service.service.BallotService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/ballot")
public class BallotController {

  private final BallotService ballotService;
  private final ElectionClient electionClient;
  private final UserClient userClient;

  public BallotController(BallotService ballotService, ElectionClient electionClient, UserClient userClient) {
    this.electionClient = electionClient;
    this.userClient = userClient;
    this.ballotService = ballotService;
  }

  @PostMapping("/create")
  public ResponseEntity<?> createBallot(@RequestBody Ballot ballot) {
    System.out.println("Creating ballot: " + ballot);

    if (!electionClient.isElectionExists(ballot.getElectionId())) {
      return ResponseEntity
          .badRequest()
          .body(Map.of("error", "Election with ID " + ballot.getElectionId() + " does not exist."));
    }

    if (!userClient.isVoterExists(ballot.getVoterId())) {
      return ResponseEntity
          .badRequest()
          .body(Map.of("error", "Voter with ID " + ballot.getVoterId() + " does not exist."));
    }

    if (ballotService.userCreatedBallot(ballot.getVoterId(), ballot.getElectionId())) {
      return ResponseEntity
          .badRequest()
          .body(Map.of("error", "Ballot already created for this voter and election."));
    }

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
      Ballot updated = ballotService.updateBallot(id, ballot.getStatus());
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

  @GetMapping("/voter/{voterId}/election/{electionId}/exists")
  public ResponseEntity<Boolean> userCreatedBallot(@PathVariable int voterId, @PathVariable int electionId) {
    boolean exists = ballotService.userCreatedBallot(voterId, electionId);
    return ResponseEntity.ok(exists);
  }

  @GetMapping("/voter/{voterId}/status")
  public ResponseEntity<Ballot> getBallotStatusByVoterId(@PathVariable int voterId) {
    Ballot ballot = ballotService.getBallotStatusByVoterId(voterId);
    if (ballot != null) {
      return ResponseEntity.ok(ballot);
    } else {
      return ResponseEntity.notFound().build();
    }
  }

=======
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
>>>>>>> 1cb4c965f8e279a98a673d4f3c78942ea3cb9064
}