package com.masti.modules.project;

import com.masti.commons.dtos.ProjectDto;
import com.masti.modules.HomeView;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.grid.dataview.GridListDataView;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.Route;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


@Route(value = "/projects", layout = HomeView.class)
public class ProjectView extends VerticalLayout implements ProjectPresenter.View{
    private Binder<ProjectDto> binder;
    private Grid<ProjectDto> projectDtoGrid;
    private Dialog projectDialog;
    private Button openDialog;
    private Button cancelButton;
    private Button saveButton;
    private ProjectPresenter presenter;
    private GridListDataView<ProjectDto> projectDtoGridListDataView;

    @Autowired
    public ProjectView(ProjectPresenter presenter){
        this.presenter = presenter;
        this.presenter.setView(this);
    }


    @PostConstruct
    @Override
    public void init() {
        initGrid();
        initProjectFormDialog();
        initListeners();
        add(projectDtoGrid, openDialog, projectDialog);
        initGridData();
    }

    public void initGrid(){
        projectDtoGrid = new Grid<>();
        projectDtoGrid.addColumn(ProjectDto::getName).setHeader("Name");
        projectDtoGrid.addColumn(ProjectDto::getShortName).setHeader("Short Name");
        projectDtoGrid.addThemeVariants(GridVariant.LUMO_ROW_STRIPES);
    }

    public void initProjectFormDialog(){
        openDialog = new Button("Add Project", VaadinIcon.PLUS.create());
        cancelButton = new Button("Cancel");
        saveButton = new Button("Save");

        cancelButton.addThemeVariants(ButtonVariant.LUMO_ERROR);
        saveButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS);
        projectDialog = new Dialog();
        TextField projectName = new TextField("Project Name");
        TextField shortName = new TextField("Short Name");
        projectDialog.add(new VerticalLayout(projectName, shortName, new HorizontalLayout(cancelButton, saveButton)));
        binder = new Binder<>();
        binder.forField(projectName).bind(ProjectDto::getName, ProjectDto::setName);
        binder.forField(shortName).bind(ProjectDto::getShortName, ProjectDto::setShortName);

    }

    public void initListeners(){
        openDialog.addClickListener(e->{
            projectDialog.open();
            binder.setBean(new ProjectDto());
        });

        saveButton.addClickListener(e->{
            ProjectDto bean = binder.getBean();
            presenter.saveProject(bean);
            refreshGrid(bean);
            projectDialog.close();
        });
        cancelButton.addClickListener(e->{
           if(projectDialog.isOpened()){
               projectDialog.close();
           }
        });

    }



    public void initGridData(){
        if(Objects.nonNull(projectDtoGrid)){
            List<ProjectDto> projectDtos = new ArrayList<>();
            projectDtos.addAll(presenter.getAllProjects());
            projectDtoGridListDataView = projectDtoGrid.setItems(projectDtos);
        }
    }

    public void refreshGrid(ProjectDto projectDto){
        if(Objects.nonNull(projectDtoGridListDataView) && Objects.nonNull(projectDto)){
            projectDtoGridListDataView.addItem(projectDto);
        }else{
            init();
        }

    }

}
