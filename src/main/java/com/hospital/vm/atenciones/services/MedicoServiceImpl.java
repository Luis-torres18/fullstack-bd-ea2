package com.hospital.vm.atenciones.services;

import com.hospital.vm.atenciones.exceptions.MedicoInexistenteException;
import com.hospital.vm.atenciones.models.Medico;
import com.hospital.vm.atenciones.repositories.MedicoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.nio.ReadOnlyBufferException;
import java.util.List;

@Service
public class MedicoServiceImpl implements MedicoService{

    @Autowired
    private MedicoRepository medicoRepository;

    @Transactional(readOnly = true)
    @Override
    public List<Medico> findAll(){
        return this.medicoRepository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Medico findById() {
        return this.medicoRepository.findById(id).orElseThrow(
                () -> new MedicoInexistenteException("Medico no encontrado")
        );
    }

    @Transactional(readOnly = true)
    @Override
    public Medico findByRun(String run) {
        return this.medicoRepository.findById(run).orElseThrow(
                () -> new MedicoInexistenteException("Medico ocn rut "+run+" no encontrado")
        );
    }

    @Override
    public List<Medico> findAll() {
        return List.of();
    }

    @Override
    public Medico save(Medico medico) {
        return null;
    }

    @Override
    public void deleteById(Long id) {

    }

    @Override
    public Medico updateById(Long id, Medico medico) {
        return this.medicoRepository.findById(id).map(Medico -> {
            // element.setRun(medico.getRun());
            element.setJefeTurno(medico.getJefeTurno());
            element.setNombrecompleto(medico.getNombreComepleto());
            return this.medicoRepository.save(element);

        }).orElseThrow(
                () -> new MedicoInexistenteException("El medico con id: "+id+" no existe")

        ;
    }

}
