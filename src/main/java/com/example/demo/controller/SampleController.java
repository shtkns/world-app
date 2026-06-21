package com.example.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.ModelAndView;

import com.example.demo.dto.CityDto;
import com.example.demo.dto.LanguageDto;
import com.example.demo.dto.LanguageTalkerByCountryDto;
import com.example.demo.dto.LanguageTalkerDto;
import com.example.demo.entity.City;
import com.example.demo.entity.Country;
import com.example.demo.service.SampleService;

import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class SampleController {

    private final SampleService sampleService;

    @GetMapping("/")
    public ModelAndView showTestPage(ModelAndView mv) {
        mv.setViewName("home");
        return mv;
    }

    @GetMapping("/country")
    public ModelAndView showCountryPage(ModelAndView mv) {
        List<Country> countries = sampleService.findAllCountries();
        mv.addObject("countries", countries);
        mv.setViewName("country");
        return mv;
    }

    @GetMapping("/country/name/{name}")
    public ModelAndView redirectToCountryDetailPage(
            @PathVariable("name") String name,
            ModelAndView mv) {
        List<Country> countries = sampleService.findAllCountries();
        String code = "";
        for (Country country : countries) {
            if (country.getName().equals(name)) {
                code = country.getCode();
                break;
            }
        }
        mv.setViewName("redirect:/country/" + code);
        return mv;
    }

    @GetMapping("/country/{code}")
    public ModelAndView showCountryDetailPage(
            @PathVariable("code") String code,
            ModelAndView mv) {
        Country country = sampleService.findCountryByCode(code);
        mv.addObject("country", country);
        mv.setViewName("country-detail");
        return mv;
    }

    @GetMapping("/country/{code}/cities")
    public ModelAndView showCountryCitiesPage(
            @PathVariable("code") String code,
            ModelAndView mv) {
        List<CityDto> cities = sampleService.findCitiesByCode(code);
        String countryName = cities.isEmpty() ? "" : cities.get(0).getCountryName();
        mv.addObject("code", code);
        mv.addObject("cities", cities);
        mv.addObject("countryName", countryName);
        mv.setViewName("country-cities");
        return mv;
    }

    @GetMapping("/city")
    public ModelAndView showCityPage(ModelAndView mv) {
        List<CityDto> cityDtos = sampleService.findAllCities();
        mv.addObject("cities", cityDtos);
        mv.setViewName("city");
        return mv;
    }

    @GetMapping("/language")
    public ModelAndView showCountryLanguagePage(ModelAndView mv) {
        List<LanguageTalkerDto> languageTalkerDtos = sampleService.findLanguagesByTalkers();
        mv.addObject("languageTalkers", languageTalkerDtos);
        mv.setViewName("language");
        return mv;
    }

    @GetMapping("/country/{code}/languages")
    public ModelAndView showCountryLanguageDetailPage(
            @PathVariable("code") String code,
            ModelAndView mv) {
        List<LanguageDto> languageDtos = sampleService.findLanguagesByCode(code);
        String countryName = languageDtos.isEmpty() ? "" : languageDtos.get(0).getCountryName();
        mv.addObject("code", code);
        mv.addObject("languages", languageDtos);
        mv.addObject("countryName", countryName);
        mv.setViewName("country-language");
        return mv;
    }

    @GetMapping("/language/{language}")
    public ModelAndView showLanguageDetailPage(
            @PathVariable("language") String language,
            ModelAndView mv) {
        List<LanguageTalkerByCountryDto> languageTalkerByCountryDtos = sampleService
                .findLanguageTalkersByCountry(language);
        mv.addObject("languageName", language);
        mv.addObject("languages", languageTalkerByCountryDtos);
        mv.setViewName("language-detail");
        return mv;
    }

}
