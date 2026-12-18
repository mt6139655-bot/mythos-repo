package com.mythos.controller;

import com.mythos.dto.CreateSubmissionRequest;
import com.mythos.dto.ReviewSubmissionRequest;
import com.mythos.dto.SubmissionResponse;
import com.mythos.service.SubmissionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/submissions")
@RequiredArgsConstructor
public class SubmissionController {

    private final SubmissionService submissionService;

    @PostMapping("/create")
    @PreAuthorize("hasRole('CONTRIBUTOR')")
    public ResponseEntity<SubmissionResponse> createSubmission(
            @Valid @RequestBody CreateSubmissionRequest request,
            Authentication authentication) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(submissionService.createSubmission(
                        request, authentication.getName()));
    }

    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<SubmissionResponse>> getAllSubmissions() {

        return ResponseEntity.ok(
                submissionService.getAllSubmissions());
    }

    @GetMapping("/pending")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<SubmissionResponse>> getPendingSubmissions() {

        return ResponseEntity.ok(
                submissionService.getPendingSubmissions());
    }

    @GetMapping("/my-submissions")
    @PreAuthorize("hasRole('CONTRIBUTOR')")
    public ResponseEntity<List<SubmissionResponse>> getMySubmissions(
            Authentication authentication) {

        return ResponseEntity.ok(
                submissionService.getMySubmissions(
                        authentication.getName()));
    }

    @PutMapping("/review/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SubmissionResponse> reviewSubmission(
            @PathVariable Long id,
            @Valid @RequestBody ReviewSubmissionRequest request) {

        return ResponseEntity.ok(
                submissionService.reviewSubmission(id, request));
    }
}
