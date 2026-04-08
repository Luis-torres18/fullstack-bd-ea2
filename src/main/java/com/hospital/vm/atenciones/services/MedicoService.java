package com.hospital.vm.atenciones.services;

import com.hospital.vm.atenciones.models.Medico;

import java.util.List;

public interface MedicoService {
    List<Medico> findAll();
    Medico findById();
    Medico findByRun();
    Medico save(Medico medico);
    void deleteById(Long id);

    Medico updateById(Long id, Medico medico);
}
