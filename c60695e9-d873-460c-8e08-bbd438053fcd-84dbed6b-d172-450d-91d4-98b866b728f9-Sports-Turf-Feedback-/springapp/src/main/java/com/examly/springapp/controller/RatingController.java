package com.examly.springapp.controller;

import com.examly.springapp.model.Rating;
import com.examly.springapp.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ratings")
public class RatingController {

  @Autowired
  private RatingService ratingService;

  // Add rating
  @PostMapping
  public ResponseEntity<Rating> addRating(@RequestBody Rating rating) {
    return new ResponseEntity<>(ratingService.addRating(rating), HttpStatus.CREATED);
  }

  // Get all ratings
  @GetMapping
  public ResponseEntity<List<Rating>> getAllRatings() {
    return ResponseEntity.ok(ratingService.getAllRatings());
  }
}

