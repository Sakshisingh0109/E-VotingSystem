package com.smile.onlinevoting.converter;

import com.smile.onlinevoting.dto.DeleteCandidateResponse;

public class DeleteCandidateConverter {
    public static DeleteCandidateResponse deleteCandidate() {

        DeleteCandidateResponse response=new DeleteCandidateResponse();

        response.setMessage("Candidate deleted successfully.");

        return response;
    }
}
