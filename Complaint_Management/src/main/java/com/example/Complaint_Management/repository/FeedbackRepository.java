package com.example.Complaint_Management.repository;

import com.example.Complaint_Management.entity.Feedback;
import com.example.Complaint_Management.entity.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    Optional<Feedback> findByComplaint(Complaint complaint);
}