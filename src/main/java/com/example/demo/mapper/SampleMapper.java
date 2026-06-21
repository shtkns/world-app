package com.example.demo.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.example.demo.dto.CityDto;
import com.example.demo.dto.LanguageDto;
import com.example.demo.dto.LanguageTalkerByCountryDto;
import com.example.demo.dto.LanguageTalkerDto;
import com.example.demo.entity.Country;

@Mapper
public interface SampleMapper {

    @Select("""
            SELECT * FROM country
            """)
    public List<Country> findAllCountries();

    @Select("""
            SELECT * FROM country
            WHERE code = #{code}
            """)
    public Country findCountryByCode(String code);

    @Select("""
            SELECT A.Name, B.Name countryName, A.District, A.Population
            FROM city A
                LEFT JOIN country B ON A.CountryCode = B.Code
            """)
    public List<CityDto> findAllCities();

    @Select("""
            SELECT A.Name, B.Name countryName, A.District, A.Population
            FROM city A
                LEFT JOIN country B ON A.CountryCode = B.Code
            WHERE A.CountryCode = #{code}
            """)
    public List<CityDto> findCitiesByCode(String code);

    @Select("""
            SELECT B.Name countryName, A.Language, A.IsOfficial, A.Percentage
            FROM countrylanguage A
                LEFT JOIN country B ON A.CountryCode = B.Code
            """)
    public List<LanguageDto> findAllLanguages();

    @Select("""
            SELECT B.Name countryName, A.Language, A.IsOfficial, A.Percentage
            FROM countrylanguage A
                LEFT JOIN country B ON A.CountryCode = B.Code
            WHERE A.CountryCode = #{code}
            ORDER BY A.Percentage DESC
            """)
    public List<LanguageDto> findLanguagesByCode(String code);

    @Select("""
            SELECT A.Language, SUM(B.Population * A.Percentage / 100) totalTalkers
            FROM countrylanguage A
                LEFT JOIN country B ON A.CountryCode = B.Code
            GROUP BY A.Language
            ORDER BY totalTalkers DESC
            """)
    public List<LanguageTalkerDto> findLanguagesByTalkers();

    @Select("""
            SELECT A.Language, B.Name countryName, SUM(B.Population * A.Percentage / 100) talkerCount
            FROM countrylanguage A
                LEFT JOIN country B ON A.CountryCode = B.Code
            WHERE A.Language = #{language}
            GROUP BY A.Language, B.Name
            ORDER BY talkerCount DESC
            """)
    public List<LanguageTalkerByCountryDto> findLanguageTalkersByCountry(String language);

}
