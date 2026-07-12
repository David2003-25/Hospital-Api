package com.hospital.hospital_api.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.hospital_api.model.Paciente;
import com.hospital.hospital_api.service.PacienteServiceImplement;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;





@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteServiceImplement pacienteServiceImplement;

    PacienteController(PacienteServiceImplement pacienteServiceImplement) {
        this.pacienteServiceImplement = pacienteServiceImplement;
    }

    @PostMapping("/crear")
    public ResponseEntity<Paciente> crearPaciente(@RequestBody Paciente paciente){
        if (!pacienteServiceImplement.buscarPaciente(paciente.getId()).isEmpty()) {
            return ResponseEntity.status(409).build();
        }
        pacienteServiceImplement.crearPaciente(paciente);
        return ResponseEntity.status(201).build();
    }

    @PutMapping("/actualizar")
    public ResponseEntity<Paciente> actualizarPaciente(@RequestBody Paciente paciente){
        if (pacienteServiceImplement.buscarPaciente(paciente.getId()).isEmpty()) {
            return ResponseEntity.status(409).build();
        }
        pacienteServiceImplement.actualizarPaciente(paciente);
        return ResponseEntity.status(204).build();
    }

    @GetMapping("/buscarPaciente/{id}")
    public ResponseEntity<Optional<Paciente>> buscarPaciente(@PathVariable int id) {
        Optional<Paciente> paciente = pacienteServiceImplement.buscarPaciente(id);
        if (paciente.isEmpty()) {
            return ResponseEntity.status(404).build();
        }
        return ResponseEntity.status(200).body(paciente);
    }
    
    @GetMapping("/listarPacientes")
    public ResponseEntity<List<Paciente>> mostratTodoLosPacientes() {
        List<Paciente> pacientes = pacienteServiceImplement.mostrarTodosLosPacientes();
        if (pacientes.isEmpty()) {
            return ResponseEntity.status(404).build();
        }
        return ResponseEntity.status(200).body(pacientes);
    }
    
    @DeleteMapping("/borrarPaciente/{id}")
    public ResponseEntity<Paciente> borrarPaciente(@PathVariable int id){
        if (pacienteServiceImplement.buscarPaciente(id).isEmpty()) {
            return ResponseEntity.status(404).build();
        }
        pacienteServiceImplement.borrarPaciente(id);
        return ResponseEntity.status(204).build();
    }
}
