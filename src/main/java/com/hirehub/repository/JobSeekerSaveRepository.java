package com.hirehub.repository;

import com.hirehub.entity.JobSeekerSave;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JobSeekerSaveRepository extends JpaRepository<JobSeekerSave, Integer> {

    List<JobSeekerSave> findByUserUserAccountId(Integer userAccountId);

    Optional<JobSeekerSave> findByUserUserAccountIdAndJobJobPostId(Integer userAccountId, Integer jobPostId);

    boolean existsByUserUserAccountIdAndJobJobPostId(Integer userAccountId, Integer jobPostId);
}
