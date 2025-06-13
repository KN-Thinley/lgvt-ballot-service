package com.lgvt.ballot_service.service;

import com.lgvt.ballot_service.entity.Ballot;
import com.lgvt.ballot_service.enums.BallotStatus;

import java.util.List;
import java.util.Optional;

public interface BallotService {
    Ballot createBallot(Ballot ballot);

    Optional<Ballot> getBallotById(int id);

    List<Ballot> getAllBallots();

    Ballot updateBallot(int id, BallotStatus updatedBallot);

    void deleteBallot(int id);

    boolean checkBallotExists(int id);

    boolean userCreatedBallot(int voterId, int electionId);

    Ballot getBallotStatusByVoterId(int voterId);
}