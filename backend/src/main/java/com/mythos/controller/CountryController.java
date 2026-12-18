package com.mythos.controller;

import com.mythos.dto.CountryRequest;
import com.mythos.dto.CountryResponse;
import com.mythos.service.CountryService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/countries")
@RequiredArgsConstructor
public class CountryController {

    private final CountryService countryService;

    @PostMapping("/add-country")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CountryResponse> addCountry(
            @Valid @RequestBody CountryRequest request) {

        return ResponseEntity.ok(
                countryService.addCountry(request));
    }

    @GetMapping("/all-countries")
    @PreAuthorize("hasAnyRole('READER', 'CONTRIBUTOR', 'ADMIN')")
    public ResponseEntity<List<CountryResponse>> getAllCountries() {

        return ResponseEntity.ok(
                countryService.getAllCountries());
    }

    @GetMapping("/country-by-id/{id}")
    @PreAuthorize("hasAnyRole('READER', 'CONTRIBUTOR', 'ADMIN')")
    public ResponseEntity<CountryResponse> getCountryById(
            @PathVariable Long id) {

        return countryService.getCountryById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/update-country/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CountryResponse> updateCountry(
            @PathVariable Long id,
            @Valid @RequestBody CountryRequest request) {

        return countryService.updateCountry(id, request)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/delete-country/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteCountry(
            @PathVariable Long id) {

        boolean deleted = countryService.deleteCountry(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
