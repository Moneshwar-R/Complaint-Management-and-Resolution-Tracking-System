package com.example.Complaint_Management.service;

import com.example.Complaint_Management.entity.Complaint;
import com.example.Complaint_Management.entity.User;
import com.example.Complaint_Management.repository.ComplaintRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ComplaintService {
    
    @Autowired
    private ComplaintRepository complaintRepository;
    
    public Complaint saveComplaint(Complaint complaint) {
        return complaintRepository.save(complaint);
    }
    
    public List<Complaint> findByComplainant(User complainant) {
        return complaintRepository.findByComplainant(complainant);
    }
    
    public List<Complaint> findByAssignedTo(User assignedTo) {
        return complaintRepository.findByAssignedTo(assignedTo);
    }
    
    public List<Complaint> findAllComplaints() {
        return complaintRepository.findAll();
    }
    
    public Optional<Complaint> findById(Long id) {
        return complaintRepository.findById(id);
    }
    
    public Complaint assignComplaint(Long complaintId, User assignedTo) {
        Optional<Complaint> complaint = complaintRepository.findById(complaintId);
        if (complaint.isPresent()) {
            Complaint c = complaint.get();
            c.setAssignedTo(assignedTo);
            c.setStatus(Complaint.Status.ASSIGNED);
            c.setUpdatedAt(LocalDateTime.now());
            return complaintRepository.save(c);
        }
        return null;
    }
    
    public Complaint updateStatus(Long complaintId, Complaint.Status status, String resolution) {
        Optional<Complaint> complaint = complaintRepository.findById(complaintId);
        if (complaint.isPresent()) {
            Complaint c = complaint.get();
            c.setStatus(status);
            c.setUpdatedAt(LocalDateTime.now());
            if (status == Complaint.Status.RESOLVED) {
                c.setResolvedAt(LocalDateTime.now());
                c.setResolution(resolution);
            }
            return complaintRepository.save(c);
        }
        return null;
    }
}