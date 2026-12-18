package com.mythos.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
public class Submission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String culture;

    private String origin;

    @Column(length = 2000)
    private String description;

    @Column(length = 5000)
    private String story;

    private String imageUrl;

    @Enumerated(EnumType.STRING)
    private SubmissionStatus status = SubmissionStatus.PENDING;

    private String rejectionReason;

    private LocalDateTime submittedAt = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "contributor_id", nullable = false)
    private User contributor;

    @ManyToOne
    @JoinColumn(name = "country_id", nullable = false)
    private Country country;
}
