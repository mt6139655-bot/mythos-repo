package com.mythos.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MythResponse {

    private Long id;
    private String title;
    private String culture;
    private String origin;
    private String description;
    private String story;
    private String imageUrl;

    private Long countryId;
    private String countryName;
}
