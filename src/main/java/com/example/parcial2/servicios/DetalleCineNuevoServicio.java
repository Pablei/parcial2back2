package com.example.parcial2.servicios;

import com.example.parcial2.Cine;
import com.example.parcial2.DetalleCine;
import com.example.parcial2.dto.NuevoDetalleDTO;
import com.example.parcial2.mapper.DetalleCineMapper;
import com.example.parcial2.repositorios.ICineRepositorio;
import com.example.parcial2.repositorios.IDetalleCineRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
//PROFESOR.. DEBI PEDIR AYUDA A LA IA
//NO SABIA COMO DEFINIR LA CLAVES FORANEAS PARA RELACIONAR DETALLESCINE CON CINE
@Service
public class DetalleCineNuevoServicio {
    private final IDetalleCineRepositorio detalleCineRepositorio;
    private final ICineRepositorio cineRepositorio;
    private final DetalleCineMapper detalleCineMapper;

    @Autowired
    public DetalleCineNuevoServicio(IDetalleCineRepositorio detalleCineRepositorio, ICineRepositorio cineRepositorio, DetalleCineMapper detalleCineMapper) {
        this.detalleCineRepositorio = detalleCineRepositorio;
        this.cineRepositorio = cineRepositorio;
        this.detalleCineMapper = detalleCineMapper;
    }

    public DetalleCine guardarDetalle (NuevoDetalleDTO nuevoDetalleDTO){
        Cine cine = cineRepositorio.findById(nuevoDetalleDTO.getCineId())
                .orElseThrow(() -> new RuntimeException("Cine no encontrado con id: " + nuevoDetalleDTO.getCineId()));

        DetalleCine detalleCine = detalleCineMapper.nuevodetalleCineDtoAdetalleCine(nuevoDetalleDTO);
        detalleCine.setCine(cine);
        return detalleCineRepositorio.save(detalleCine);
    }

}
