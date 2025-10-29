package com.example.Complaint_Management.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "feedback")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Feedback {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToOne
    @JoinColumn(name = "complaint_id", nullable = false)
    private Complaint complaint;
    
    @Column(nullable = false)
    private Integer rating;
    
    @Column(length = 500)
    private String comments;
    
    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}