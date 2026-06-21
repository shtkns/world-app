package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.CityDto;
import com.example.demo.dto.LanguageDto;
import com.example.demo.dto.LanguageTalkerByCountryDto;
import com.example.demo.dto.LanguageTalkerDto;
import com.example.demo.entity.City;
import com.example.demo.entity.Country;
import com.example.demo.mapper.SampleMapper;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class SampleService {

    private final SampleMapper sampleMapper;

    public List<Country> findAllCountries() {
        return sampleMapper.findAllCountries();
    }

    public Country findCountryByCode(String code) {
        return sampleMapper.findCountryByCode(code);
    }

    public List<CityDto> findAllCities() {
        return sampleMapper.findAllCities();
    }

    public List<CityDto> findCitiesByCode(String code) {
        return sampleMapper.findCitiesByCode(code);
    }

    public List<LanguageDto> findAllLanguages() {
        return sampleMapper.findAllLanguages();
    }

    public List<LanguageDto> findLanguagesByCode(String code) {
        return sampleMapper.findLanguagesByCode(code);
    }

    public List<LanguageTalkerDto> findLanguagesByTalkers() {
        return sampleMapper.findLanguagesByTalkers();
    }

    public List<LanguageTalkerByCountryDto> findLanguageTalkersByCountry(String language) {
        return sampleMapper.findLanguageTalkersByCountry(language);
    }

}
