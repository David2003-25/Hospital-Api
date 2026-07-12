package com.hospital.hospital_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.hospital_api.model.Paciente;

public interface PacienteRepository extends JpaRepository<Paciente, Integer>{

}
