package com.example.bitlabbackend.Repository;

import com.example.bitlabbackend.Entity.Build;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BuildRepository extends JpaRepository<Build, String> {
}