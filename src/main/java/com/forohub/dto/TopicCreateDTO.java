package com.forohub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class TopicCreateDTO {
    @NotBlank @Size(max=120)
    public String title;
    @NotBlank @Size(max=4000)
    public String message;
    @NotBlank @Size(max=80)
    public String author;
    @NotBlank @Size(max=80)
    public String course;
}
