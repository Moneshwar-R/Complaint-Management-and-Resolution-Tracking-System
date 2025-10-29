package com.example.Complaint_Management.controller;

import com.example.Complaint_Management.entity.Complaint;
import com.example.Complaint_Management.entity.User;
import com.example.Complaint_Management.entity.Feedback;
import com.example.Complaint_Management.service.ComplaintService;
import com.example.Complaint_Management.service.UserService;
import com.example.Complaint_Management.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
public class ComplaintController {

    @Autowired
    private ComplaintService complaintService;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private FeedbackService feedbackService;

    @GetMapping("/dashboard")
    public String dashboard(Model model, Authentication auth) {
        User user = userService.findByUsername(auth.getName()).orElse(null);
        if (user != null) {
            List<Complaint> complaints;
            if (user.getRole() == User.Role.ADMIN) {
                complaints = complaintService.findAllComplaints();
            } else if (user.getRole() == User.Role.STAFF) {
                complaints = complaintService.findByAssignedTo(user);
            } else {
                complaints = complaintService.findByComplainant(user);
            }
            model.addAttribute("complaints", complaints);
            model.addAttribute("user", user);
        }
        return "dashboard";
    }

    @GetMapping("/complaint/new")
    public String newComplaint(Model model) {
        model.addAttribute("complaint", new Complaint());
        return "complaint-form";
    }

    @PostMapping("/complaint/new")
    public String createComplaint(@ModelAttribute Complaint complaint, Authentication auth) {
        User user = userService.findByUsername(auth.getName()).orElse(null);
        complaint.setComplainant(user);
        complaintService.saveComplaint(complaint);
        return "redirect:/dashboard";
    }

    @GetMapping("/complaint/{id}")
    public String viewComplaint(@PathVariable Long id, Model model, Authentication auth) {
        Complaint complaint = complaintService.findById(id).orElse(null);
        User user = userService.findByUsername(auth.getName()).orElse(null);
        
        if (complaint == null || user == null) {
            return "redirect:/dashboard";
        }
        
        model.addAttribute("complaint", complaint);
        Feedback existingFeedback = feedbackService.findByComplaint(complaint).orElse(null);
        model.addAttribute("feedback", existingFeedback != null ? existingFeedback : new Feedback());
        return "complaint-detail";
    }

    @PostMapping("/complaint/{id}/feedback")
    public String submitFeedback(@PathVariable Long id, @RequestParam Integer rating, @RequestParam String comments, Authentication auth) {
        System.out.println("Feedback submission for complaint ID: " + id);
        System.out.println("Feedback rating: " + rating);
        System.out.println("Feedback comments: " + comments);
        
        Complaint complaint = complaintService.findById(id).orElse(null);
        User user = userService.findByUsername(auth.getName()).orElse(null);
        
        System.out.println("Complaint found: " + (complaint != null));
        if (complaint != null) {
            System.out.println("Complaint status: " + complaint.getStatus());
        }
        
        if (complaint != null && complaint.getStatus() == Complaint.Status.RESOLVED) {
            System.out.println("Saving feedback...");
            Feedback feedback = new Feedback();
            feedback.setComplaint(complaint);
            feedback.setRating(rating);
            feedback.setComments(comments);
            Feedback savedFeedback = feedbackService.saveFeedback(feedback);
            System.out.println("Feedback saved with ID: " + savedFeedback.getId());
            complaintService.updateStatus(id, Complaint.Status.CLOSED, complaint.getResolution());
        } else {
            System.out.println("Feedback not saved - conditions not met");
        }
        return "redirect:/complaint/" + id;
    }


}