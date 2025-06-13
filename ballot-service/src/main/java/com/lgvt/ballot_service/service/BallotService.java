<<<<<<< HEAD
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
=======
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
>>>>>>> 1cb4c965f8e279a98a673d4f3c78942ea3cb9064
}