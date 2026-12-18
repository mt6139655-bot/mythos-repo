package com.mythos.controller;

import com.mythos.dto.CreateMythRequest;
import com.mythos.dto.UpdateMythRequest;
import com.mythos.dto.MythResponse;
import com.mythos.service.MythService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/myths")
@RequiredArgsConstructor
public class MythController {

    private final MythService mythService;

    @PostMapping("/add-myth")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<MythResponse> addMyth(
            @Valid @RequestBody CreateMythRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mythService.addMyth(request));
    }

    @GetMapping("/all-myths")
    @PreAuthorize("hasAnyRole('READER', 'CONTRIBUTOR', 'ADMIN')")
    public ResponseEntity<Page<MythResponse>> getAllMyths(
            @PageableDefault(
                    size = 10,
                    sort = "id",
                    direction = Sort.Direction.DESC)
            Pageable pageable) {

        return ResponseEntity.ok(
                mythService.getAllMyths(pageable));
    }

    @GetMapping("/myth-by-id/{id}")
    @PreAuthorize("hasAnyRole('READER', 'CONTRIBUTOR', 'ADMIN')")
    public ResponseEntity<MythResponse> getMythById(
            @PathVariable Long id) {

        return mythService.getMythById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/update-myth/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<MythResponse> updateMyth(
            @PathVariable Long id,
            @Valid @RequestBody UpdateMythRequest request) {

        return mythService.updateMyth(id, request)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // All roles can search myths
    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('READER', 'CONTRIBUTOR', 'ADMIN')")
    public ResponseEntity<Page<MythResponse>> searchMyths(

            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String culture,
            @RequestParam(required = false) String origin,
            @RequestParam(required = false) Long countryId,

            @PageableDefault(
                    size = 10,
                    sort = "id",
                    direction = Sort.Direction.DESC)
            Pageable pageable) {

        return ResponseEntity.ok(
                mythService.searchMyths(
                        keyword,
                        culture,
                        origin,
                        countryId,
                        pageable));
    }

    @DeleteMapping("/delete-myth/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteMyth(
            @PathVariable Long id) {

        boolean deleted = mythService.deleteMyth(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
