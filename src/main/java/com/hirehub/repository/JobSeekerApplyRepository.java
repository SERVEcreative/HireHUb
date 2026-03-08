package com.hirehub.repository;

import com.hirehub.entity.JobSeekerApply;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JobSeekerApplyRepository extends JpaRepository<JobSeekerApply, Integer> {

    List<JobSeekerApply> findByUserUserAccountId(Integer userAccountId);

    Optional<JobSeekerApply> findByUserUserAccountIdAndJobJobPostId(Integer userAccountId, Integer jobPostId);

    boolean existsByUserUserAccountIdAndJobJobPostId(Integer userAccountId, Integer jobPostId);
}
