package com.example.Complaint_Management.repository;

import com.example.Complaint_Management.entity.Complaint;
import com.example.Complaint_Management.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
    List<Complaint> findByComplainant(User complainant);
    List<Complaint> findByAssignedTo(User assignedTo);
    List<Complaint> findByStatus(Complaint.Status status);
}