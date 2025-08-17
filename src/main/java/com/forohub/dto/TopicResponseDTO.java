package com.forohub.dto;

import com.forohub.domain.topic.Topic;
import com.forohub.domain.topic.TopicStatus;
import java.time.Instant;

public class TopicResponseDTO {
    public Long id;
    public String title;
    public String message;
    public String author;
    public String course;
    public TopicStatus status;
    public Instant createdAt;
    public Instant updatedAt;

    public static TopicResponseDTO of(Topic t){
        TopicResponseDTO dto = new TopicResponseDTO();
        dto.id = t.getId();
        dto.title = t.getTitle();
        dto.message = t.getMessage();
        dto.author = t.getAuthor();
        dto.course = t.getCourse();
        dto.status = t.getStatus();
        dto.createdAt = t.getCreatedAt();
        dto.updatedAt = t.getUpdatedAt();
        return dto;
    }
}
