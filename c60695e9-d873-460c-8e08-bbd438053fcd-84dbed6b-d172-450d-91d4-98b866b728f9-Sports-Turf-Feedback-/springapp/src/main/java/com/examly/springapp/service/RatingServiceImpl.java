package com.examly.springapp.service;

import com.examly.springapp.model.Rating;
import com.examly.springapp.repository.RatingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RatingServiceImpl implements RatingService {

  @Autowired
  private RatingRepo ratingRepo;

  @Override
  public Rating addRating(Rating rating) {
    return ratingRepo.save(rating);
  }

  @Override
  public List<Rating> getAllRatings() {
    return ratingRepo.findAll();
  }
}

