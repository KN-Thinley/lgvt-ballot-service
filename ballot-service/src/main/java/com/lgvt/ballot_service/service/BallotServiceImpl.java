<<<<<<< HEAD
package com.lgvt.ballot_service.service;

import com.lgvt.ballot_service.client.ElectionClient;
import com.lgvt.ballot_service.client.UserClient;
import com.lgvt.ballot_service.entity.Ballot;
import com.lgvt.ballot_service.enums.BallotStatus;
import com.lgvt.ballot_service.repository.BallotRepository;
import com.lgvt.ballot_service.service.BallotService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BallotServiceImpl implements BallotService {

    private final BallotRepository ballotRepository;

    public BallotServiceImpl(BallotRepository ballotRepository) {
        this.ballotRepository = ballotRepository;
    }

    @Override
    public Ballot createBallot(Ballot ballot) {

        return ballotRepository.save(ballot);
    }

    @Override
    public Optional<Ballot> getBallotById(int id) {
        return ballotRepository.findById(id);
    }

    @Override
    public List<Ballot> getAllBallots() {
        return ballotRepository.findAll();
    }

    @Override
    public Ballot updateBallot(int id, BallotStatus ballotStatus) {
        return ballotRepository.findById(id).map(existingBallot -> {
            // Update only fields that can change (skip id and createdAt)
            existingBallot.setStatus(ballotStatus);
            return ballotRepository.save(existingBallot);
        }).orElseThrow(() -> new RuntimeException("Ballot not found with id " + id));
    }

    @Override
    public void deleteBallot(int id) {
        ballotRepository.deleteById(id);
    }

    @Override
    public boolean checkBallotExists(int id) {
        return ballotRepository.existsById(id);
    }

    @Override
    public boolean userCreatedBallot(int voterId, int electionId) {
        return ballotRepository.existsByVoterIdAndElectionId(voterId, electionId);
    }

    @Override
    public Ballot getBallotStatusByVoterId(int voterId) {
        return ballotRepository.getBallotStatusByVoterId(voterId);
    }

=======
package com.lgvt.ballot_service.service;

import com.lgvt.ballot_service.entity.Ballot;
import com.lgvt.ballot_service.repository.BallotRepository;
import com.lgvt.ballot_service.service.BallotService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BallotServiceImpl implements BallotService {

    private final BallotRepository ballotRepository;

    public BallotServiceImpl(BallotRepository ballotRepository) {
        this.ballotRepository = ballotRepository;
    }

    @Override
    public Ballot createBallot(Ballot ballot) {
        return ballotRepository.save(ballot);
    }

    @Override
    public Optional<Ballot> getBallotById(int id) {
        return ballotRepository.findById(id);
    }

    @Override
    public List<Ballot> getAllBallots() {
        return ballotRepository.findAll();
    }

    @Override
    public Ballot updateBallot(int id, Ballot updatedBallot) {
        return ballotRepository.findById(id).map(existingBallot -> {
            // Update only fields that can change (skip id and createdAt)
            existingBallot.setElectionId(updatedBallot.getElectionId());
            existingBallot.setVoterId(updatedBallot.getVoterId());
            existingBallot.setDocument_url(updatedBallot.getDocument_url());
            existingBallot.setUserId(updatedBallot.getUserId());
            existingBallot.setStatus(updatedBallot.getStatus());
            existingBallot.setApplicationType(updatedBallot.getApplicationType());
            existingBallot.setEmail(updatedBallot.getEmail());
            existingBallot.setPhoneNumber(updatedBallot.getPhoneNumber());
            existingBallot.setReason(updatedBallot.getReason());
            existingBallot.setEmbassy(updatedBallot.getEmbassy());
            return ballotRepository.save(existingBallot);
        }).orElseThrow(() -> new RuntimeException("Ballot not found with id " + id));
    }

    @Override
    public void deleteBallot(int id) {
        ballotRepository.deleteById(id);
    }

    @Override
    public boolean checkBallotExists(int id) {
        return ballotRepository.existsById(id);
    }
>>>>>>> 1cb4c965f8e279a98a673d4f3c78942ea3cb9064
}