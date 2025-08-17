package com.example.forumhub.web.controller;

import com.example.forumhub.domain.entity.Topic;
import com.example.forumhub.repository.TopicRepository;
import com.example.forumhub.web.dto.*;
import com.example.forumhub.web.mapper.TopicMapper;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicController {
    private final TopicRepository repository;

    public TopicController(TopicRepository repository) { this.repository = repository; }

    @PostMapping
    @Transactional
    public ResponseEntity<?> create(@RequestBody @Valid TopicCreateDTO dto, UriComponentsBuilder uriBuilder) {
        // regra: evitar duplicados (mesmo título e mensagem)
        if (repository.existsByTituloIgnoreCaseAndMensagemIgnoreCase(dto.titulo(), dto.mensagem())) {
            return ResponseEntity.status(409).body("Tópico duplicado (título e mensagem já existentes).");
        }
        Topic entity = TopicMapper.toEntity(dto);
        Topic saved = repository.save(entity);
        URI location = uriBuilder.path("/topicos/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(TopicMapper.toResponse(saved));
    }

    @GetMapping
    public ResponseEntity<List<TopicResponseDTO>> list() {
        var list = repository.findAll().stream().map(TopicMapper::toResponse).toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> detail(@PathVariable Long id) {
        return repository.findById(id)
                .<ResponseEntity<?>>map(t -> ResponseEntity.ok(TopicMapper.toResponse(t)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody @Valid TopicUpdateDTO dto) {
        var opt = repository.findById(id);
        if (opt.isEmpty()) return ResponseEntity.notFound().build();

        // Verifica duplicidade se título e mensagem foram alterados para um par já existente
        boolean duplicated = repository.existsByTituloIgnoreCaseAndMensagemIgnoreCase(dto.titulo(), dto.mensagem());
        if (duplicated && !(opt.get().getTitulo().equalsIgnoreCase(dto.titulo()) && opt.get().getMensagem().equalsIgnoreCase(dto.mensagem()))) {
            return ResponseEntity.status(409).body("Tópico duplicado (título e mensagem já existentes).");
        }

        var entity = opt.get();
        TopicMapper.updateEntity(entity, dto);
        return ResponseEntity.ok(TopicMapper.toResponse(entity));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<?> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
