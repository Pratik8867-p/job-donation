package com.pratik.jobdonationportal.controller;

import com.pratik.jobdonationportal.repository.ApplicantRepository;
import com.pratik.jobdonationportal.repository.JobRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private ApplicantRepository applicantRepository;

    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session) {

        if (session.getAttribute("admin") == null) {
            return "redirect:/login";
        }

        model.addAttribute("totalJobs",
                jobRepository.count());

        model.addAttribute("totalApplications",
                applicantRepository.count());

        model.addAttribute("pendingCount",
                applicantRepository.countByStatus("Pending"));

        model.addAttribute("selectedCount",
                applicantRepository.countByStatus("Selected"));

        model.addAttribute("rejectedCount",
                applicantRepository.countByStatus("Rejected"));

        return "dashboard";
    }
}