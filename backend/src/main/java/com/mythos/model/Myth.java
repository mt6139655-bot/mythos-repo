package com.mythos.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "myths")
public class Myth {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String culture;
    private String origin;
    private String description;

    @Column(columnDefinition = "TEXT")
    private String story;

    private String imageUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "country_id", nullable = false)
    private Country country;

    // Empty constructor required by JPA
    public Myth() {
    }
}
