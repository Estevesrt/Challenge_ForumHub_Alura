package com.example.forumhub.repository;

import com.example.forumhub.domain.entity.Topic;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicRepository extends JpaRepository<Topic, Long> {
    boolean existsByTituloIgnoreCaseAndMensagemIgnoreCase(String titulo, String mensagem);
}
