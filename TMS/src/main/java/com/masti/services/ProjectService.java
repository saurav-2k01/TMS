package com.masti.services;

import com.masti.commons.dtos.ProjectDto;

import java.util.List;

public interface ProjectService {
    ProjectDto save(ProjectDto ProjectDto);

    void markAsDeactive(ProjectDto ProjectDto);

    ProjectDto findById(Long id);

    List<ProjectDto> findAllProjects();
}
