package com.example.parcial2.servicios;

import com.example.parcial2.Cine;
import com.example.parcial2.Sala;
import com.example.parcial2.dto.NuevaSalaDTO;
import com.example.parcial2.mapper.SalaMapper;
import com.example.parcial2.repositorios.ICineRepositorio;
import com.example.parcial2.repositorios.ISalaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalaServicio {
    private final ISalaRepositorio salaRepositorio;
    private final SalaMapper salaMapper;
    private final ICineRepositorio cineRepositorio;

@Autowired
    public SalaServicio(ISalaRepositorio salaRepositorio, SalaMapper salaMapper, ICineRepositorio cineRepositorio) {
        this.salaRepositorio = salaRepositorio;
        this.salaMapper = salaMapper;
        this.cineRepositorio = cineRepositorio;
    }

    public Sala guardarSala (NuevaSalaDTO nuevaSalaDTO){
        Cine cine = cineRepositorio.findById(nuevaSalaDTO.getCineId())
                .orElseThrow(() -> new RuntimeException("Cine no encontrado con id: " + nuevaSalaDTO.getCineId()));

        Sala sala = salaMapper.nuevaSalaDtoAsala(nuevaSalaDTO);
        sala.setCine(cine);
        return salaRepositorio.save(sala);
    }
}
