package com.example.Complaint_Management.service;

import com.example.Complaint_Management.entity.Feedback;
import com.example.Complaint_Management.entity.Complaint;
import com.example.Complaint_Management.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class FeedbackService {
    
    @Autowired
    private FeedbackRepository feedbackRepository;
    
    public Feedback saveFeedback(Feedback feedback) {
        return feedbackRepository.save(feedback);
    }
    
    public Optional<Feedback> findByComplaint(Complaint complaint) {
        return feedbackRepository.findByComplaint(complaint);
    }
}