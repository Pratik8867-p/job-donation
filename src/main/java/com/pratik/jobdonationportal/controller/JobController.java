package com.pratik.jobdonationportal.controller;

import com.pratik.jobdonationportal.entity.Job;
import com.pratik.jobdonationportal.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class JobController {

    @Autowired
    private JobRepository jobRepository;

    @GetMapping("/jobs")
    public String jobs(Model model) {
        model.addAttribute("jobs", jobRepository.findAll());
        return "jobs";
    }

    @GetMapping("/post-job")
    public String postJob(Model model) {
        model.addAttribute("job", new Job());
        return "post-job";
    }

    @PostMapping("/save-job")
    public String saveJob(@ModelAttribute Job job) {
        jobRepository.save(job);
        return "redirect:/jobs";
    }

    @GetMapping("/delete-job/{id}")
    public String deleteJob(@PathVariable Long id) {
        jobRepository.deleteById(id);
        return "redirect:/jobs";
    }

    @GetMapping("/edit-job/{id}")
    public String editJob(@PathVariable Long id, Model model) {

        Job job = jobRepository.findById(id).orElse(null);

        model.addAttribute("job", job);

        return "edit-job";
    }

    @PostMapping("/update-job")
    public String updateJob(@ModelAttribute Job job) {

        jobRepository.save(job);

        return "redirect:/jobs";
    }

    @GetMapping("/search")
    public String searchJobs(@RequestParam("keyword") String keyword,
                             Model model) {

        model.addAttribute(
                "jobs",
                jobRepository.findByTitleContainingIgnoreCase(keyword)
        );

        return "jobs";
    }
}