package com.smile.onlinevoting.converter;

import com.smile.onlinevoting.dto.VoteResponse;
import com.smile.onlinevoting.entity.VoteDetails;

public class VoteConverter {


    public static VoteResponse voteCandidate() {

        VoteResponse voteDetails=new VoteResponse();

        voteDetails.setMessage("Your vote has been recorded successfully.");
        return voteDetails;
    }
}
