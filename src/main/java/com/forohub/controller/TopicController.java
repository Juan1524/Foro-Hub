package com.forohub.controller;

import com.forohub.domain.topic.Topic;
import com.forohub.dto.TopicCreateDTO;
import com.forohub.dto.TopicUpdateDTO;
import com.forohub.dto.TopicResponseDTO;
import com.forohub.service.TopicService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/topics")
public class TopicController {

    private final TopicService service;
    public TopicController(TopicService service){ this.service = service; }

    @PostMapping
    public ResponseEntity<TopicResponseDTO> create(@RequestBody @Valid TopicCreateDTO dto){
        Topic t = service.create(dto);
        return ResponseEntity.ok(TopicResponseDTO.of(t));
    }

    @GetMapping
    public ResponseEntity<Page<TopicResponseDTO>> findAll(@PageableDefault(size=10, sort = "createdAt") Pageable pageable){
        Page<TopicResponseDTO> page = service.findAll(pageable).map(TopicResponseDTO::of);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicResponseDTO> findById(@PathVariable Long id){
        return ResponseEntity.ok(TopicResponseDTO.of(service.findById(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TopicResponseDTO> update(@PathVariable Long id, @RequestBody @Valid TopicUpdateDTO dto){
        return ResponseEntity.ok(TopicResponseDTO.of(service.update(id, dto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
