package com.mythos.service;

import com.mythos.dto.CreateSubmissionRequest;
import com.mythos.dto.ReviewSubmissionRequest;
import com.mythos.dto.SubmissionResponse;
import com.mythos.model.*;
import com.mythos.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final UserRepository userRepository;
    private final CountryRepository countryRepository;
    private final MythRepository mythRepository;

    public SubmissionResponse createSubmission(
            CreateSubmissionRequest request, String email) {

        User contributor = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        Country country = countryRepository.findById(request.getCountryId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Country not found"));

        Submission submission = new Submission();

        submission.setTitle(request.getTitle());
        submission.setCulture(request.getCulture());
        submission.setOrigin(request.getOrigin());
        submission.setDescription(request.getDescription());
        submission.setStory(request.getStory());
        submission.setImageUrl(request.getImageUrl());
        submission.setContributor(contributor);
        submission.setCountry(country);
        submission.setStatus(SubmissionStatus.PENDING);
        submission.setSubmittedAt(LocalDateTime.now());

        Submission savedSubmission =
                submissionRepository.save(submission);

        return mapToResponse(savedSubmission);
    }

    @Transactional(readOnly = true)
    public List<SubmissionResponse> getAllSubmissions() {

        return submissionRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<SubmissionResponse> getPendingSubmissions() {

        return submissionRepository.findByStatus(
                        SubmissionStatus.PENDING)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<SubmissionResponse> getMySubmissions(String email) {

        User contributor = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        return submissionRepository.findByContributorId(contributor.getId())
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public SubmissionResponse reviewSubmission(
            Long id, ReviewSubmissionRequest request) {

        Submission submission = submissionRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Submission not found"));

        if (submission.getStatus() != SubmissionStatus.PENDING) {
            throw new IllegalStateException(
                    "This submission has already been reviewed");
        }

        if (request.getApproved()) {

            Myth myth = new Myth();

            myth.setTitle(submission.getTitle());
            myth.setCulture(submission.getCulture());
            myth.setOrigin(submission.getOrigin());
            myth.setDescription(submission.getDescription());
            myth.setStory(submission.getStory());
            myth.setImageUrl(submission.getImageUrl());
            myth.setCountry(submission.getCountry());

            mythRepository.save(myth);

            submission.setStatus(SubmissionStatus.APPROVED);
            submission.setRejectionReason(null);

        } else {

            if (request.getRejectionReason() == null ||
                    request.getRejectionReason().isBlank()) {
                throw new IllegalArgumentException(
                        "Rejection reason is required");
            }

            submission.setStatus(SubmissionStatus.REJECTED);
            submission.setRejectionReason(
                    request.getRejectionReason());
        }

        Submission updatedSubmission =
                submissionRepository.save(submission);

        return mapToResponse(updatedSubmission);
    }

    private SubmissionResponse mapToResponse(Submission submission) {

        return new SubmissionResponse(
                submission.getId(),
                submission.getTitle(),
                submission.getCulture(),
                submission.getOrigin(),
                submission.getDescription(),
                submission.getStory(),
                submission.getImageUrl(),
                submission.getStatus(),
                submission.getRejectionReason(),
                submission.getSubmittedAt(),
                submission.getContributor().getId(),
                submission.getContributor().getName(),
                submission.getCountry().getId(),
                submission.getCountry().getName()
        );
    }
}
