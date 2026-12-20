package com.example.hh_ai_hunter;

import com.example.hh_ai_hunter.dto.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class HhParserService {
    private final RestClient restClient = RestClient.create();
    private final VacancyRepository vacancyRepository;

    public HhParserService(VacancyRepository vacancyRepository){
        this.vacancyRepository = vacancyRepository;
    }

    public List<Vacancy> getBaza(){
        return vacancyRepository.findAll();
    }

    public List<Vacancy> getVacancies(String query){
        TrudvsemResponse trudvsemResponse = restClient.
                get().
                uri("https://opendata.trudvsem.ru/api/v1/vacancies?text={query}&limit=10", query).
                header("User-Agent", "HhAiHunter/1.0 (semenchinprog@gmail.com)").
                retrieve().
                body(TrudvsemResponse.class);

        if(trudvsemResponse == null || trudvsemResponse.results() == null || trudvsemResponse.results().vacancies() == null) return List.of();

        List<Vacancy> vacancies = trudvsemResponse
                .results()
                .vacancies()
                .stream()
                .map(TrudvsemWrapper::vacancy)
                .map(vacancy -> new Vacancy(vacancy.id(),
                        vacancy.jobName(),
                        vacancy.company() != null && vacancy.company().name() != null ? vacancy.company().name() : "не задано",
                        vacancy.salaryMin(),
                        vacancy.duty() != null ? vacancy.duty() : "no description available")).toList();


        return vacancyRepository.saveAll(vacancies);
    }
}
