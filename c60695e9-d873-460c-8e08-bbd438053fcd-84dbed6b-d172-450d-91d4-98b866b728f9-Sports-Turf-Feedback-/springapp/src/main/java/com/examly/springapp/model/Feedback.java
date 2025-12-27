package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Feedback {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int feedbackId;
  private String comment;
  private int rating;

  public Feedback() {}

  public Feedback(int feedbackId, String comment, int rating) {
    this.feedbackId = feedbackId;
    this.comment = comment;
    this.rating = rating;
  }

  public int getFeedbackId() { return feedbackId; }
  public void setFeedbackId(int feedbackId) { this.feedbackId = feedbackId; }
  public String getComment() { return comment; }
  public void setComment(String comment) { this.comment = comment; }
  public int getRating() { return rating; }
  public void setRating(int rating) { this.rating = rating; }
}

