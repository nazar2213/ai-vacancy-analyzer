package com.example.hh_ai_hunter.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record TrudvsemVacancy(String id, @JsonProperty("job-name") String jobName, @JsonProperty("salary_min") Integer salaryMin, String duty, TrudvsemCompany company){}
