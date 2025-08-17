package com.forohub.service;

import com.forohub.domain.topic.Topic;
import com.forohub.domain.topic.TopicStatus;
import com.forohub.dto.TopicCreateDTO;
import com.forohub.dto.TopicUpdateDTO;
import com.forohub.repository.TopicRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TopicService {
    private final TopicRepository repo;
    public TopicService(TopicRepository repo){ this.repo = repo; }

    @Transactional
    public Topic create(TopicCreateDTO dto){
        Topic t = new Topic();
        t.setTitle(dto.title);
        t.setMessage(dto.message);
        t.setAuthor(dto.author);
        t.setCourse(dto.course);
        t.setStatus(TopicStatus.OPEN);
        return repo.save(t);
    }

    public Page<Topic> findAll(Pageable pageable){
        return repo.findAll(pageable);
    }

    public Topic findById(Long id){
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Tópico no encontrado"));
    }

    @Transactional
    public Topic update(Long id, TopicUpdateDTO dto){
        Topic t = findById(id);
        t.setTitle(dto.title);
        t.setMessage(dto.message);
        t.setCourse(dto.course);
        return repo.save(t);
    }

    @Transactional
    public void delete(Long id){
        Topic t = findById(id);
        repo.delete(t);
    }
}
