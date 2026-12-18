package com.mythos.service;

import com.mythos.dto.CreateMythRequest;
import com.mythos.dto.UpdateMythRequest;
import com.mythos.dto.MythResponse;

import com.mythos.model.Myth;
import com.mythos.model.Country;

import com.mythos.repository.MythRepository;
import com.mythos.repository.CountryRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.criteria.Predicate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class MythService {

    private final MythRepository mythRepository;
    private final CountryRepository countryRepository;

    public MythResponse addMyth(CreateMythRequest request) {

        Country country = countryRepository.findById(request.getCountryId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Country not found"));

        Myth myth = new Myth();

        myth.setTitle(request.getTitle());
        myth.setCulture(request.getCulture());
        myth.setOrigin(request.getOrigin());
        myth.setDescription(request.getDescription());
        myth.setStory(request.getStory());
        myth.setImageUrl(request.getImageUrl());
        myth.setCountry(country);

        return mapToResponse(mythRepository.save(myth));
    }

    @Transactional(readOnly = true)
    public Page<MythResponse> getAllMyths(Pageable pageable) {

        return mythRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    @Transactional(readOnly = true)
    public Optional<MythResponse> getMythById(Long id) {

        return mythRepository.findById(id)
                .map(this::mapToResponse);
    }

    public Optional<MythResponse> updateMyth(
            Long id, UpdateMythRequest request) {

        return mythRepository.findById(id)
                .map(myth -> {

                    Country country = countryRepository
                            .findById(request.getCountryId())
                            .orElseThrow(() ->
                                    new IllegalArgumentException(
                                            "Country not found"));

                    myth.setTitle(request.getTitle());
                    myth.setCulture(request.getCulture());
                    myth.setOrigin(request.getOrigin());
                    myth.setDescription(request.getDescription());
                    myth.setStory(request.getStory());
                    myth.setImageUrl(request.getImageUrl());
                    myth.setCountry(country);

                    return mapToResponse(mythRepository.save(myth));
                });
    }

    @Transactional(readOnly = true)
    public Page<MythResponse> searchMyths(
            String keyword,
            String culture,
            String origin,
            Long countryId,
            Pageable pageable) {

        Specification<Myth> specification =
                (root, query, criteriaBuilder) -> {

                    List<Predicate> predicates = new ArrayList<>();

                    if (keyword != null && !keyword.isBlank()) {

                        String value = "%" + keyword.toLowerCase() + "%";

                        predicates.add(criteriaBuilder.or(
                                criteriaBuilder.like(
                                        criteriaBuilder.lower(root.get("title")),
                                        value),
                                criteriaBuilder.like(
                                        criteriaBuilder.lower(root.get("description")),
                                        value),
                                criteriaBuilder.like(
                                        criteriaBuilder.lower(root.get("story")),
                                        value)
                        ));
                    }

                    if (culture != null && !culture.isBlank()) {
                        predicates.add(criteriaBuilder.like(
                                criteriaBuilder.lower(root.get("culture")),
                                "%" + culture.toLowerCase() + "%"));
                    }

                    if (origin != null && !origin.isBlank()) {
                        predicates.add(criteriaBuilder.like(
                                criteriaBuilder.lower(root.get("origin")),
                                "%" + origin.toLowerCase() + "%"));
                    }

                    if (countryId != null) {
                        predicates.add(criteriaBuilder.equal(
                                root.get("country").get("id"),
                                countryId));
                    }

                    return criteriaBuilder.and(
                            predicates.toArray(new Predicate[0]));
                };

        return mythRepository.findAll(specification, pageable)
                .map(this::mapToResponse);
    }

    public boolean deleteMyth(Long id) {

        if (!mythRepository.existsById(id)) {
            return false;
        }

        mythRepository.deleteById(id);
        return true;
    }

    private MythResponse mapToResponse(Myth myth) {

        MythResponse response = new MythResponse();

        response.setId(myth.getId());
        response.setTitle(myth.getTitle());
        response.setCulture(myth.getCulture());
        response.setOrigin(myth.getOrigin());
        response.setDescription(myth.getDescription());
        response.setStory(myth.getStory());
        response.setImageUrl(myth.getImageUrl());

        response.setCountryId(myth.getCountry().getId());
        response.setCountryName(myth.getCountry().getName());

        return response;
    }
}
