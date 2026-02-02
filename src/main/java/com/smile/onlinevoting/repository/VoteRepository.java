package com.smile.onlinevoting.repository;

import com.smile.onlinevoting.dto.VoteResultResponse;
import com.smile.onlinevoting.entity.VoteDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;


public interface VoteRepository extends JpaRepository<VoteDetails, Long> {
    
    boolean existsByVoterId(Long voterId);

    @Query("""
            select new com.smile.onlinevoting.dto.VoteResultResponse
            (c.id,c.username, c.firstname, c.lastname, count(v))
            from CandidateDetails c
            join VoteDetails v
                on c.id=v.candidateId
            group by c.id, c.username
            order by count(v) DESC
            """)
    List<VoteResultResponse> countVotes();
}
