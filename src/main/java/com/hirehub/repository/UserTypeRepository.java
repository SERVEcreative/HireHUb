package com.hirehub.repository;

import com.hirehub.entity.UsersType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserTypeRepository extends JpaRepository<UsersType, Integer> {
}
