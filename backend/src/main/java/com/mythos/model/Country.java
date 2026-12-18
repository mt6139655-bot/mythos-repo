package com.mythos.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "countries")
public class Country {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String region;
    private String description;

    // One Country can have many Myths
    @OneToMany(mappedBy = "country")
    private List<Myth> myths = new ArrayList<>();

    // Empty constructor required by JPA
    public Country() {
    }
}
