<<<<<<< HEAD
package com.lgvt.ballot_service.repository;

import com.lgvt.ballot_service.entity.Ballot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BallotRepository extends JpaRepository<Ballot, Integer> {
  boolean existsByVoterIdAndElectionId(int voterId, int electionId);

  Ballot getBallotStatusByVoterId(int voterId);

}
=======
package com.lgvt.ballot_service.repository;

import com.lgvt.ballot_service.entity.Ballot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BallotRepository extends JpaRepository<Ballot, Integer> {
}
>>>>>>> 1cb4c965f8e279a98a673d4f3c78942ea3cb9064
