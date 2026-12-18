package com.mythos.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CountryResponse {

    private Long id;
    private String name;
    private String region;
    private String description;
    private int mythCount;
}
