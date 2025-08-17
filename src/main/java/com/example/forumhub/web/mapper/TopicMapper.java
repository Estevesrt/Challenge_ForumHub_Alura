package com.example.forumhub.web.mapper;

import com.example.forumhub.domain.entity.Topic;
import com.example.forumhub.domain.enums.TopicStatus;
import com.example.forumhub.web.dto.*;

public class TopicMapper {
    public static Topic toEntity(TopicCreateDTO dto) {
        return Topic.builder()
                .titulo(dto.titulo())
                .mensagem(dto.mensagem())
                .autor(dto.autor())
                .curso(dto.curso())
                .status(TopicStatus.ABERTO)
                .build();
    }

    public static void updateEntity(Topic entity, TopicUpdateDTO dto) {
        entity.setTitulo(dto.titulo());
        entity.setMensagem(dto.mensagem());
        entity.setAutor(dto.autor());
        entity.setCurso(dto.curso());
        entity.setStatus(TopicStatus.valueOf(dto.status().toUpperCase()));
    }

    public static TopicResponseDTO toResponse(Topic t) {
        return new TopicResponseDTO(
                t.getId(),
                t.getTitulo(),
                t.getMensagem(),
                t.getDataCriacao(),
                t.getStatus().name(),
                t.getAutor(),
                t.getCurso()
        );
    }
}
