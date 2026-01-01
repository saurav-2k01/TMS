package com.masti.modules.ticket;

import com.masti.commons.components.CustomComponent;
import com.masti.commons.components.CustomProgressBar;
import com.masti.commons.dtos.ProjectDto;
import com.masti.commons.dtos.TicketDto;
import com.masti.modules.HomeView;
import com.vaadin.flow.component.Unit;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.grid.HeaderRow;
import com.vaadin.flow.component.grid.dataview.GridListDataView;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationException;
import com.vaadin.flow.data.provider.ListDataProvider;
import com.vaadin.flow.function.ValueProvider;
import com.vaadin.flow.router.Route;
import jakarta.annotation.PostConstruct;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Route(value = "/tickets", layout = HomeView.class)
public class TicketView extends VerticalLayout implements TicketPresenter.View {
    private Grid<TicketDto> ticketDtoGrid;
    private Button addTicketButton;
    private Dialog dialog;
    private Binder<TicketDto> binder;
    private TicketPresenter ticketPresenter;
    private ComboBox<ProjectDto> projectDtoComboBox;
    private Div summaryPanel;
    private TextField projectShortName;
    private Button openDialogButton;
    private Button saveButton;
    private Button cancelButton;
    private GridListDataView<TicketDto> ticketDtoGridListDataView;
    private CustomProgressBar ticketHours;

    @Autowired
    public TicketView(TicketPresenter presenter) {
        ticketPresenter = presenter;
        presenter.setView(this);
    }

    private void initGrid() {
        ticketDtoGrid = new Grid<>();
        ticketDtoGrid.addColumn(t -> (Objects.nonNull(t.getProjectDto()) && Objects.nonNull(t.getProjectDto().getName()))
                ? t.getProjectDto().getName()
                : StringUtils.EMPTY
        ).setHeader("Project").setKey("project-name");
        ticketDtoGrid.addColumn(t -> (Objects.nonNull(t.getProjectDto()) && Objects.nonNull(t.getProjectDto().getShortName()))
                ? t.getProjectDto().getShortName()
                : StringUtils.EMPTY).setHeader("Short Name.").setKey("project-short-name");
        ticketDtoGrid.addColumn(TicketDto::getTicketNo).setHeader("Ticket No.").setKey("ticket-no");
        ticketDtoGrid.addColumn(TicketDto::getAssignedHours).setHeader("Assigned Hours");
        ticketDtoGrid.addColumn(TicketDto::getConsumedHours).setHeader("Consumed Hours");
        ticketDtoGrid.addColumn(TicketDto::getRemainingHours).setHeader("Remaining Hours");
        ticketDtoGrid.setWidth(65, Unit.PERCENTAGE);
        ticketDtoGrid.addThemeVariants(GridVariant.LUMO_ROW_STRIPES);
        ticketDtoGrid.getColumns().forEach(column -> {
            column.setResizable(true);
            column.setSortable(true);
        });
    }

    private void initListeners() {

        ticketDtoGrid.addItemClickListener(e -> {
            TicketDto item = e.getItem();
            projectDtoComboBox.setValue(e.getItem().getProjectDto());
            projectDtoComboBox.setReadOnly(true);
            binder.setBean(item);
            binder.setReadOnly(true);
            dialog.open();
            saveButton.setEnabled(false);
            updateSingleTicketHours(item.getAssignedHours(), item.getConsumedHours());
        });

        projectDtoComboBox.addValueChangeListener(e -> {
            projectShortName.setValue(Objects.nonNull(e.getValue())?e.getValue().getShortName():StringUtils.EMPTY);
        });

        openDialogButton.addClickListener(e -> {
            dialog.open();
            binder.setBean(new TicketDto());
        });

        cancelButton.addClickListener(e -> {
            if (dialog.isOpened()) {
                dialog.close();
                updateTotalTicketHours();
                projectDtoComboBox.setValue(null);
                projectShortName.setValue(StringUtils.EMPTY);
            }

        });

        saveButton.addClickListener(e -> {
            TicketDto bean = binder.getBean();
            bean.setProjectDto(projectDtoComboBox.getValue());
            ticketPresenter.saveTicket(bean);
            refreshGrid(bean);
            updateTotalTicketHours();
            dialog.close();
        });
    }


    private void initCreateTicketDialog() {
        openDialogButton = new Button("Add Ticket");
        cancelButton = new Button("Cancel");
        saveButton = new Button("Save");

        openDialogButton.addThemeVariants(ButtonVariant.LUMO_CONTRAST);
        cancelButton.addThemeVariants(ButtonVariant.LUMO_ERROR);
        saveButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS);

        dialog = new Dialog();
        projectDtoComboBox = new ComboBox<>("Project");
        projectDtoComboBox.setItems(ticketPresenter.getAllProjects());
        projectDtoComboBox.setItemLabelGenerator(ProjectDto::getName);
        projectShortName = new TextField("Project Shortname");
        TextField ticketNumber = new TextField("Ticket Number");
        NumberField assignedHours = new NumberField("Assigned hours");
        DatePicker dueDate = new DatePicker("Due Date");
        TextArea description = new TextArea("Description");
        description.setSizeFull();
        projectShortName.setReadOnly(true);

        dialog.add(new VerticalLayout(
                projectDtoComboBox,
                new HorizontalLayout(projectShortName, ticketNumber),
                new HorizontalLayout(assignedHours, dueDate),
                description,
                new HorizontalLayout(cancelButton, saveButton)
        ));
//        TicketDto
        binder = new Binder<>();
        binder.forField(ticketNumber).bind(TicketDto::getTicketNo, TicketDto::setTicketNo);
        binder.forField(assignedHours).bind(TicketDto::getAssignedHours, TicketDto::setAssignedHours);
        binder.forField(dueDate).bind(TicketDto::getDueDate, TicketDto::setDueDate);
        binder.forField(description).bind(TicketDto::getDescription, TicketDto::setDescription);
    }


    @PostConstruct
    @Override
    public void init() {
        setWidthFull();
        initGrid();
        initSummaryInfoPanel();
        initCreateTicketDialog();
        initListeners();
        HorizontalLayout horizontalLayout = new HorizontalLayout(ticketDtoGrid, summaryPanel);
        horizontalLayout.setWidthFull();
        add(horizontalLayout, openDialogButton);
        initGridData();
    }

    public void refreshGrid(TicketDto ticketDto) {
        if (Objects.nonNull(ticketDtoGridListDataView) && Objects.nonNull(ticketDto)) {
            ticketDtoGridListDataView.addItem(ticketDto);
            ticketDtoGridListDataView.refreshAll();
        } else {
            initGridData();
        }
    }

    public void initGridData() {
        if (Objects.nonNull(ticketDtoGrid)) {
            List<TicketDto> ticketDtos = new ArrayList<>();
            ticketDtos.addAll(ticketPresenter.getAllTickets());
            ticketDtoGridListDataView = ticketDtoGrid.setItems(ticketDtos);
            initGridFilter();
        }
    }

    public void initSummaryInfoPanel() {
        summaryPanel = new Div();
        ticketHours = new CustomProgressBar("Ticket Hours", "Consumed", "Remaining");
        updateTotalTicketHours();
    }

    public void updateTotalTicketHours() {
        ticketHours.setValues(ticketPresenter.getTotalAssignedHours(), ticketPresenter.getTotalConsumedHours(), "hrs.");
        summaryPanel.add(ticketHours);
        summaryPanel.setWidth(30, Unit.PERCENTAGE);
    }

    public void updateSingleTicketHours(double assignedHours, double consumedHours) {
        ticketHours.setValues(assignedHours, consumedHours, "hrs.");
        summaryPanel.add(ticketHours);
        summaryPanel.setWidth(30, Unit.PERCENTAGE);
    }

    private void initGridFilter() {
        TicketFilter ticketFilter = new TicketFilter(ticketDtoGridListDataView);
        ticketDtoGrid.getHeaderRows().clear();
        HeaderRow headerRow = ticketDtoGrid.appendHeaderRow();
        headerRow.getCell(ticketDtoGrid.getColumnByKey("project-name")).setComponent(
                CustomComponent.createFilterHeader(ticketFilter::setName));
        headerRow.getCell(ticketDtoGrid.getColumnByKey("project-short-name")).setComponent(
                CustomComponent.createFilterHeader(ticketFilter::setShortName));
        headerRow.getCell(ticketDtoGrid.getColumnByKey("ticket-no")).setComponent(
                CustomComponent.createFilterHeader(ticketFilter::setTicketNo));

    }


}
