package com.example.hh_ai_hunter;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.Objects;

@Entity
@Table(name = "vacancies")
public class Vacancy {
    @Id
    private String id;
    private String title;
    private String company;
    private Integer salaryFrom;
    @Column(columnDefinition = "TEXT")
    private String duty;

    public Vacancy(String id, String title, String company, int salaryFrom, String duty){
        this.id = id;
        this.title = title;
        this.company = company;
        this.salaryFrom = salaryFrom;
        this.duty = duty;
    }

    public Vacancy(){}

    public String getTitle() {
        return title;
    }

    public String getCompany() {
        return company;
    }

    public int getSalaryFrom() {
        return salaryFrom;
    }

    public String getId() {
        return id;
    }

    public String getDuty() {
        return duty;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Vacancy vacancy = (Vacancy) o;
        return Objects.equals(id, vacancy.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
