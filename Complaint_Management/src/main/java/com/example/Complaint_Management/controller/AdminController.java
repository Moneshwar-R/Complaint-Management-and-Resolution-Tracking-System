package com.example.Complaint_Management.controller;

import com.example.Complaint_Management.entity.Complaint;
import com.example.Complaint_Management.entity.User;
import com.example.Complaint_Management.service.ComplaintService;
import com.example.Complaint_Management.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private ComplaintService complaintService;
    
    @Autowired
    private UserService userService;

    @GetMapping("/complaints")
    public String manageComplaints(Model model) {
        model.addAttribute("complaints", complaintService.findAllComplaints());
        model.addAttribute("staffUsers", userService.findStaffUsers());
        return "admin/complaints";
    }

    @PostMapping("/complaint/{id}/assign")
    public String assignComplaint(@PathVariable Long id, @RequestParam Long staffId) {
        User staff = userService.findAllUsers().stream()
                .filter(u -> u.getId().equals(staffId))
                .findFirst().orElse(null);
        if (staff != null) {
            complaintService.assignComplaint(id, staff);
        }
        return "redirect:/admin/complaints";
    }

    @PostMapping("/complaint/{id}/status")
    public String updateStatus(@PathVariable Long id, 
                              @RequestParam Complaint.Status status,
                              @RequestParam(required = false) String resolution) {
        complaintService.updateStatus(id, status, resolution);
        return "redirect:/admin/complaints";
    }
}