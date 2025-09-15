package com.ey.controller;
 
import com.ey.dto.SubmitRequest;
import com.ey.entity.Result;
import com.ey.service.SubmissionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
@RestController
@RequestMapping("/submission")
public class SubmissionController {
 
    private final SubmissionService submissionService;
 
    public SubmissionController(SubmissionService submissionService) {
        this.submissionService = submissionService;
    }
 
    @PostMapping("/{assessmentId}/user/{userId}")
    public ResponseEntity<Result> submit(@PathVariable Long assessmentId,
                                         @PathVariable Long userId,
                                         @RequestBody SubmitRequest request) {
        return ResponseEntity.ok(submissionService.submit(assessmentId, userId, request));
    }
}
 