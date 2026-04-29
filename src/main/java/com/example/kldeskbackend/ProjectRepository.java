package com.example.kldeskbackend;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository
extends JpaRepository<Project, Long> {

}