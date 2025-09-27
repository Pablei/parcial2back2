package com.example.parcial2.servicios;

import com.example.parcial2.Cine;
import com.example.parcial2.dto.NuevoCineDTO;
import com.example.parcial2.mapper.CineMapper;
import com.example.parcial2.repositorios.ICineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CineServicio {
    private final ICineRepositorio cineRepositorio;
    private final CineMapper cineMapper;

    @Autowired

    public CineServicio(ICineRepositorio cineRepositorio, CineMapper cineMapper) {
        this.cineRepositorio = cineRepositorio;
        this.cineMapper = cineMapper;
    }
    public Cine guadarCine (NuevoCineDTO nuevoCineDTO){
        Cine cine = cineMapper.nuevoCineDtoACine(nuevoCineDTO);
        return cineRepositorio.save(cine);
    };
}
