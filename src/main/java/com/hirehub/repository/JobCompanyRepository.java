package com.hirehub.repository;

import com.hirehub.entity.JobCompany;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobCompanyRepository extends JpaRepository<JobCompany, Integer> {
}
