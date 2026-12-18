package com.mythos.repository;

import com.mythos.model.Submission;
import com.mythos.model.SubmissionStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubmissionRepository
        extends JpaRepository<Submission, Long> {

    List<Submission> findByStatus(SubmissionStatus status);

    List<Submission> findByContributorId(Long contributorId);
}
