package com.example.feedback.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.feedback.model.Feedback;

public interface FeedbackRepository extends MongoRepository<Feedback, String> {

    // Spring Data builds the query from the method name
    List<Feedback> findAllByOrderByCreatedAtDesc();

}

