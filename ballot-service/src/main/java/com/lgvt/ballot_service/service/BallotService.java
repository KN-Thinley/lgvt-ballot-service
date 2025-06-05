package com.lgvt.ballot_service.service;

import com.lgvt.ballot_service.entity.Ballot;

import java.util.List;
import java.util.Optional;

public interface BallotService {
    Ballot createBallot(Ballot ballot);
    Optional<Ballot> getBallotById(int id);
    List<Ballot> getAllBallots();
    Ballot updateBallot(int id, Ballot updatedBallot);
    void deleteBallot(int id);
    boolean checkBallotExists(int id);
}