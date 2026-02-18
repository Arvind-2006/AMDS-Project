package com.example.SoftwareProject.repositories;

import com.example.SoftwareProject.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepo extends JpaRepository<Doctor, Long> {
}

