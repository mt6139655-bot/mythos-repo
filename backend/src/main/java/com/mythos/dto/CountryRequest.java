package com.mythos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CountryRequest {

    @NotBlank(message = "Country name is required")
    @Size(max = 100)
    private String name;

    @NotBlank(message = "Region is required")
    private String region;

    private String description;
}
