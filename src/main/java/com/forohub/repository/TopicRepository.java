package com.forohub.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.forohub.domain.topic.Topic;
public interface TopicRepository extends JpaRepository<Topic, Long> { }
