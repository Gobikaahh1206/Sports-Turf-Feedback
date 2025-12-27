package com.examly.springapp.service;

import com.examly.springapp.model.Feedback;
import com.examly.springapp.repository.FeedbackRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedbackServiceImpl implements FeedbackService {

  @Autowired
  private FeedbackRepo feedbackRepo;

  @Override
  public Feedback addFeedback(Feedback feedback) {
    return feedbackRepo.save(feedback);
  }

  @Override
  public List<Feedback> getAllFeedbacks() {
    return feedbackRepo.findAll();
  }
}

