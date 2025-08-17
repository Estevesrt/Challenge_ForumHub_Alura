package com.example.forumhub.web.dto;

import java.time.Instant;

public record TopicResponseDTO(
        Long id,
        String titulo,
        String mensagem,
        Instant dataCriacao,
        String status,
        String autor,
        String curso
) { }
