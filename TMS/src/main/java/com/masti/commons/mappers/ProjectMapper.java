package com.masti.commons.mappers;

import com.masti.commons.dtos.ProjectDto;
import com.masti.models.ProjectEntity;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class ProjectMapper implements Mapper<ProjectEntity, ProjectDto>{

    @Override
    public ProjectDto toDto(ProjectEntity projectEntity) {
        if(Objects.isNull(projectEntity)) return null;

        return ProjectDto.builder()
                .id(projectEntity.getId())
                .name(projectEntity.getName())
                .shortName(projectEntity.getShortName())
                .isActive(projectEntity.getIsActive())
                .build();
    }

    @Override
    public ProjectEntity toEntity(ProjectDto projectDto) {
        if(Objects.isNull(projectDto)) return null;

        return ProjectEntity.builder()
                .id(projectDto.getId())
                .name(projectDto.getName())
                .shortName(projectDto.getShortName())
                .isActive(projectDto.getIsActive())
                .build();
    }
}
