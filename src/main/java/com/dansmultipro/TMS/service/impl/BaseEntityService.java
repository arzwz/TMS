package com.dansmultipro.TMS.service.impl;

import com.dansmultipro.TMS.model.BaseModel;
import com.dansmultipro.TMS.service.PrincipalService;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.util.UUID;

public abstract class BaseEntityService {
    protected PrincipalService principalService;

    @Autowired
    public void setPrincipalService(PrincipalService principalService) {
        this.principalService = principalService;
    }

    public <T extends BaseModel> T create(T entity) {
        entity.setId(UUID.randomUUID());
        entity.setCreatedAt(LocalDateTime.now());
        entity.setCreatedBy(UUID.fromString(principalService.getPrincipal().getId()));
        return entity;
    }

    public <T extends BaseModel> T update(T entity) {
        entity.setUpdatedAt(LocalDateTime.now());
        entity.setUpdatedBy(UUID.fromString(principalService.getPrincipal().getId()));
        return entity;
    }


}
