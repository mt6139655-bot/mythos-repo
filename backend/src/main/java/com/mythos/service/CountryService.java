package com.mythos.service;

import com.mythos.dto.CountryRequest;
import com.mythos.dto.CountryResponse;
import com.mythos.model.Country;
import com.mythos.repository.CountryRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CountryService {

    private final CountryRepository countryRepository;

    public CountryResponse addCountry(CountryRequest request) {

        Country country = new Country();

        country.setName(request.getName());
        country.setRegion(request.getRegion());
        country.setDescription(request.getDescription());

        return mapToResponse(countryRepository.save(country));
    }

    @Transactional(readOnly = true)
    public List<CountryResponse> getAllCountries() {

        return countryRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public Optional<CountryResponse> getCountryById(Long id) {

        return countryRepository.findById(id)
                .map(this::mapToResponse);
    }

    public Optional<CountryResponse> updateCountry(
            Long id, CountryRequest request) {

        return countryRepository.findById(id)
                .map(country -> {

                    country.setName(request.getName());
                    country.setRegion(request.getRegion());
                    country.setDescription(request.getDescription());

                    return mapToResponse(
                            countryRepository.save(country));
                });
    }

    public boolean deleteCountry(Long id) {

        if (!countryRepository.existsById(id)) {
            return false;
        }

        countryRepository.deleteById(id);
        return true;
    }

    private CountryResponse mapToResponse(Country country) {

        CountryResponse response = new CountryResponse();

        response.setId(country.getId());
        response.setName(country.getName());
        response.setRegion(country.getRegion());
        response.setDescription(country.getDescription());
        response.setMythCount(country.getMyths().size());

        return response;
    }
}