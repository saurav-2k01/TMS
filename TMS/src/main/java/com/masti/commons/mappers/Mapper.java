package com.masti.commons.mappers;

public interface Mapper <ENTITY, DTO>{
    DTO toDto(ENTITY entity);
    ENTITY toEntity(DTO dto);
}
