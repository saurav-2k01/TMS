package com.masti.services;

import com.masti.commons.dtos.ProjectDto;
import com.masti.commons.mappers.ProjectMapper;
import com.masti.repositories.ProjectRepository;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {
    @Resource
    private ProjectRepository projectRepository;
    @Resource
    private ProjectMapper projectMapper;

    @Override
    public ProjectDto save(ProjectDto ProjectDto){
        return projectMapper.toDto(projectRepository.save(projectMapper.toEntity(ProjectDto)));
    }

    @Override
    public void markAsDeactive(ProjectDto ProjectDto){
        ProjectDto.setIsActive(Boolean.FALSE);
        save(ProjectDto);
    }

    @Override
    public ProjectDto findById(Long id){
        return projectMapper.toDto(projectRepository.findById(id).orElse(null));
    }

    @Override
    public List<ProjectDto> findAllProjects(){
        return projectRepository.findAll().stream().map(projectMapper::toDto).toList();
    }
}
