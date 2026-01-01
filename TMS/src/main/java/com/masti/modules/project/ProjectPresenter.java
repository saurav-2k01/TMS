package com.masti.modules.project;

import com.masti.commons.dtos.ProjectDto;
import com.masti.services.ProjectService;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class ProjectPresenter {
    public interface  View{
        void init();
    }

    @Resource
    private ProjectService projectService;

    @Setter
    private View view;


    public void saveProject(ProjectDto projectDto){
        projectService.save(projectDto);
    }

    public List<ProjectDto> getAllProjects(){
        return projectService.findAllProjects();
    }
}
