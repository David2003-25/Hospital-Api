package com.hospital.hospital_api.service;

import java.util.List;
import java.util.Optional;

import com.hospital.hospital_api.model.Paciente;

public interface PacienteServiceImplement {
    void crearPaciente(Paciente paciente);
    void actualizarPaciente(Paciente paciente, Paciente actualizacion);
    Optional<Paciente> buscarPaciente(int id);
    List<Paciente> mostrarTodosLosPacientes();
    void borrarPaciente(int id);
}
