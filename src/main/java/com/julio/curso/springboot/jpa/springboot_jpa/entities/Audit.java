package com.julio.curso.springboot.jpa.springboot_jpa.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreRemove;
import jakarta.persistence.PreUpdate;

@MappedSuperclass
public abstract class Audit {
    @Column(name = "create_at",updatable = false)
    private LocalDateTime createTime;

    @Column(name = "update_at")
    private LocalDateTime updateTime;

    @Column(name = "delete_at")
    private LocalDateTime deleteTime;

    @PrePersist
    public void prePersist(){
        System.out.println("evento del ciclo de vida del Entity");
        this.createTime = LocalDateTime.now();
    }

    /*@PostLoad
    public void postLoad(){
    muy poco usado por que un findAll de 100000 registros devuelve esa misma cantidad de mensajes y no seria adecuado
    }*/

    @PreUpdate
    public void preUpdate(){
        System.out.println("evento del ciclo de vida de PreUpdate");
        this.updateTime = LocalDateTime.now();
    }

    @PreRemove
    public void PreRemove(){
        System.out.println("evento del ciclo de vida de PreDestroy");
        this.deleteTime = LocalDateTime.now();
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    public LocalDateTime getDeleteTime() {
        return deleteTime;
    }

    public void setDeleteTime(LocalDateTime deleteTime) {
        this.deleteTime = deleteTime;
    }
    
}
