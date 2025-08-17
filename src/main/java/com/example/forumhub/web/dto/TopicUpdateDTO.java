package com.example.forumhub.web.dto;

import jakarta.validation.constraints.NotBlank;

public record TopicUpdateDTO(
        @NotBlank String titulo,
        @NotBlank String mensagem,
        @NotBlank String autor,
        @NotBlank String curso,
        @NotBlank String status
) { }
