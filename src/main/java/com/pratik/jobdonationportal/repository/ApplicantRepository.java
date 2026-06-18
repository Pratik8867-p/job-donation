package com.pratik.jobdonationportal.repository;

import com.pratik.jobdonationportal.entity.Applicant;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApplicantRepository extends JpaRepository<Applicant, Long> {

    long countByStatus(String status);

    List<Applicant> findByNameContainingIgnoreCase(String name);
}