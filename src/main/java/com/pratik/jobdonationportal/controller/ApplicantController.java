package com.pratik.jobdonationportal.controller;

import com.pratik.jobdonationportal.entity.Applicant;
import com.pratik.jobdonationportal.repository.ApplicantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
public class ApplicantController {

    @Autowired
    private ApplicantRepository applicantRepository;

    @GetMapping("/apply-job/{id}")
    public String applyJob(@PathVariable Long id, Model model) {

        Applicant applicant = new Applicant();
        model.addAttribute("applicant", applicant);

        return "apply-job";
    }

    @PostMapping("/save-application")
    public String saveApplication(@ModelAttribute Applicant applicant) {

        applicant.setStatus("Pending");
        applicant.setAppliedDate(LocalDate.now().toString());

        applicantRepository.save(applicant);

        return "redirect:/applications";
    }

    @GetMapping("/applications")
    public String viewApplications(
            @RequestParam(required = false, defaultValue = "") String keyword,
            Model model) {

        List<Applicant> applicants;

        if (keyword.isEmpty()) {
            applicants = applicantRepository.findAll();
        } else {
            applicants = applicantRepository.findByNameContainingIgnoreCase(keyword);
        }

        model.addAttribute("applicants", applicants);

        model.addAttribute("totalCount",
                applicantRepository.count());

        model.addAttribute("selectedCount",
                applicantRepository.countByStatus("Selected"));

        model.addAttribute("rejectedCount",
                applicantRepository.countByStatus("Rejected"));

        model.addAttribute("pendingCount",
                applicantRepository.countByStatus("Pending"));

        model.addAttribute("keyword", keyword);

        return "applications";
    }

    @GetMapping("/select-applicant/{id}")
    public String selectApplicant(@PathVariable Long id) {

        Applicant applicant =
                applicantRepository.findById(id).orElse(null);

        if (applicant != null) {
            applicant.setStatus("Selected");
            applicantRepository.save(applicant);
        }

        return "redirect:/applications";
    }

    @GetMapping("/reject-applicant/{id}")
    public String rejectApplicant(@PathVariable Long id) {

        Applicant applicant =
                applicantRepository.findById(id).orElse(null);

        if (applicant != null) {
            applicant.setStatus("Rejected");
            applicantRepository.save(applicant);
        }

        return "redirect:/applications";
    }

    @GetMapping("/delete-applicant/{id}")
    public String deleteApplicant(@PathVariable Long id) {

        applicantRepository.deleteById(id);

        return "redirect:/applications";
    }
}