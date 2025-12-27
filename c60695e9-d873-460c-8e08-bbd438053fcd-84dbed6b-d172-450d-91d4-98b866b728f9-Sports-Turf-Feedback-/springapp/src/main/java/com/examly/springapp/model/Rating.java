package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Rating {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int ratingId;
  private int value;

  public Rating() {}

  public Rating(int ratingId, int value) {
    this.ratingId = ratingId;
    this.value = value;
  }

  public int getRatingId() { return ratingId; }
  public void setRatingId(int ratingId) { this.ratingId = ratingId; }
  public int getValue() { return value; }
  public void setValue(int value) { this.value = value; }
}

