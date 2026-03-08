package com.hirehub.repository;

import com.hirehub.entity.Skills;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SkillRepository extends JpaRepository<Skills, Integer> {

    List<Skills> findByJobSeekerProfileUserAccountId(Integer jobSeekerProfileId);
}
