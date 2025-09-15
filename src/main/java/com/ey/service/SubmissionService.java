package com.ey.service;
 
import com.ey.dto.SubmitRequest;
import com.ey.entity.Result;
 
public interface SubmissionService {
    Result submit(long assessmentId, long userId, SubmitRequest request);
}
 