package com.lab7.dangvansang_lab7_java6.repository;

import com.lab7.dangvansang_lab7_java6.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserRepository extends JpaRepository<AppUser, String> {
}
