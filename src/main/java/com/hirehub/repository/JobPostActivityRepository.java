package com.hirehub.repository;

import com.hirehub.entity.JobPostActivity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobPostActivityRepository extends JpaRepository<JobPostActivity, Integer> {

    List<JobPostActivity> findByPostedByUserId(Integer userId);
}
