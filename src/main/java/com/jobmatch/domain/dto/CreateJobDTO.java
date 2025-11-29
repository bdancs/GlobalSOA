package com.jobmatch.domain.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateJobDTO {

    @NotBlank(message = "O título da vaga é obrigatório")
    private String title;

    @NotBlank(message = "A descrição da vaga é obrigatória")
    private String description;

    @NotBlank(message = "A localização da vaga é obrigatória")
    private String location;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}
