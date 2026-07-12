package com.hospital.hospital_api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.hospital.hospital_api.model.Paciente;
import com.hospital.hospital_api.repository.PacienteRepository;

@Service
public class PacienteService implements PacienteServiceImplement{

    private PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository pacienteRepository){
        this.pacienteRepository = pacienteRepository;
    }

    @Override
    public void crearPaciente(Paciente paciente) {
        this.pacienteRepository.save(paciente);
    }

    @Override
    public void actualizarPaciente(Paciente paciente) {
        this.pacienteRepository.save(paciente);
    }

    @Override
    public Optional<Paciente> buscarPaciente(int id) {
        return this.pacienteRepository.findById(id);
    }

    @Override
    public List<Paciente> mostrarTodosLosPacientes() {
        return this.pacienteRepository.findAll();
    }

    @Override
    public void borrarPaciente(int id) {
        this.pacienteRepository.deleteById(id);
    }

}
