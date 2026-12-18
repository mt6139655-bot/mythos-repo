package com.mythos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateMythRequest {

    @NotBlank(message = "Title is required")
    @Size(max = 150)
    private String title;

    @NotBlank(message = "Culture is required")
    private String culture;

    @NotBlank(message = "Origin is required")
    private String origin;

    @NotBlank(message = "Description is required")
    private String description;

    @NotBlank(message = "Story is required")
    private String story;

    private String imageUrl;

    @NotNull(message = "Country ID is required")
    private Long countryId;
}
