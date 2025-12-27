package com.examly.springapp.controller;

import com.examly.springapp.model.Feedback;
import com.examly.springapp.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/feedbacks")
public class FeedbackController {

  @Autowired
  private FeedbackService feedbackService;

  // Add feedback
  @PostMapping
  public ResponseEntity<Feedback> addFeedback(@RequestBody Feedback feedback) {
    return new ResponseEntity<>(feedbackService.addFeedback(feedback), HttpStatus.CREATED);
  }

  // Get all feedbacks
  @GetMapping
  public ResponseEntity<List<Feedback>> getAllFeedbacks() {
    return ResponseEntity.ok(feedbackService.getAllFeedbacks());
  }
}

