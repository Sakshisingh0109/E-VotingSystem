package com.smile.onlinevoting.dto;

import lombok.Data;

@Data
public class VoteResultResponse {

    private Long candidateId;
    private String firstname;
    private String lastname;
    private String username;
    private Long votes;

    public VoteResultResponse(Long candidateId, String firstname,String lastname, String username,Long votes){
        this.candidateId=candidateId;
        this.lastname=lastname;
        this.firstname=firstname;
        this.username=username;
        this.votes=votes;
    }

}
