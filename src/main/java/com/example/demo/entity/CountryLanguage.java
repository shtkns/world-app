package com.example.demo.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class CountryLanguage {

    private String countryCode;
    private String language;
    private String isOfficial;
    private Double percentage;

}
