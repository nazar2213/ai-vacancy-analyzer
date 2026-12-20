package com.example.hh_ai_hunter;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class VacancyController {
    private final HhParserService hhParserService;

    public VacancyController(HhParserService hhParserService)
    {
        this.hhParserService = hhParserService;
    }

    @GetMapping("/vacancies")
    public List<Vacancy> getVacancies(@RequestParam(defaultValue = "Java") String query){
        return hhParserService.getVacancies(query);
    }

    @GetMapping("/baza/all")
    public List<Vacancy> getBaza(){
        return hhParserService.getBaza();
    }

}
