package com.zorvyn.assessment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class RecordDTO {

    @NotNull
    private Double amount;

    @NotBlank
    private String category;
}