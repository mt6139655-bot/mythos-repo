package com.mythos.dto;

import com.mythos.model.SubmissionStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class SubmissionResponse {

    private Long id;
    private String title;
    private String culture;
    private String origin;
    private String description;
    private String story;
    private String imageUrl;
    private SubmissionStatus status;
    private String rejectionReason;
    private LocalDateTime submittedAt;
    private Long contributorId;
    private String contributorName;
    private Long countryId;
    private String countryName;
}
