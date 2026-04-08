package com.hospital.vm.atenciones.models;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

/**
 * @Embeddable -> Esto es una clase que vive dentrode otra para poder registrar
 * valores antes de crear y despues de modificar
 */
@Embeddable
@Getter @Setter @NoArgsConstructor @ToString
public class Audit {

    @Column(name = "created_at")
    private LocalDateTime createAT;

    @Column(name = "update_at")
    private LocalDateTime updateAT;

    /**
     * Este metodo se ejecuta automaticamente una vez que el objeto es creado
     */
    @PrePersist
    public void prePersist(){
        this.createAT = LocalDateTime.now();
    }

    /**
     * Este metodo se ejecuta automaticamente cuando se realiza cualquier
     * actualiazcion del objeto que se encuentra asociado
     */
    @PreUpdate
    public void preUpdate(){
        this.updateAT = LocalDateTime.now();
    }
}
