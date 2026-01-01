package com.masti.modules.ticketconsumption;

import com.masti.commons.dtos.TicketConsumptionDto;
import com.masti.commons.dtos.TicketDto;
import com.masti.commons.events.EventBus;
import com.masti.modules.HomeView;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.grid.dataview.GridListDataView;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.Route;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Route(value = "/activities", layout = HomeView.class)
public class TicketConsumptionView extends VerticalLayout implements TicketConsumptionPresenter.View{
    private final TicketConsumptionPresenter presenter;
    private Grid<TicketConsumptionDto> ticketConsumptionDtoGrid;
    private GridListDataView<TicketConsumptionDto> ticketConsumptionDtoGridListDataView;
    private Binder<TicketConsumptionDto> binder;
    private ComboBox<TicketDto> ticketDtoComboBox;
    private Dialog dialog;
    private Button openDialog;
    private Button cancelButton;
    private Button saveButton;
    private Button addMoreButton;
    private NumberField remainingHours;
    @Resource
    private EventBus eventBus;


    @Autowired
    public TicketConsumptionView(TicketConsumptionPresenter presenter){
        this.presenter = presenter;
        this.presenter.setView(this);
    }

    @PostConstruct
    @Override
    public void init() {
        initGrid();
        initDialog();
        initListeners();
        add(ticketConsumptionDtoGrid, openDialog, dialog);
        initData();
    }

    public void initDialog(){
        DatePicker date = new DatePicker("Date");
        date.setValue(LocalDate.now());
        ticketDtoComboBox = new ComboBox<>("Tickets");
        ticketDtoComboBox.setItemLabelGenerator(this::getFullTicketNumber);
        ticketDtoComboBox.setItems(presenter.getAllTickets());
        remainingHours = new NumberField("Remaining Hours");
        remainingHours.setReadOnly(true);

        NumberField consumedHours = new NumberField("Consumed hours");
        openDialog = new Button("Add Activity");
        cancelButton = new Button("Cancel");
        saveButton = new Button("Save");
        addMoreButton = new Button("Add More");

        openDialog.addThemeVariants(ButtonVariant.LUMO_CONTRAST);
        saveButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS);
        cancelButton.addThemeVariants(ButtonVariant.LUMO_ERROR);
        addMoreButton.addThemeVariants(ButtonVariant.LUMO_CONTRAST);

        dialog = new Dialog(new VerticalLayout(date, ticketDtoComboBox, new HorizontalLayout(remainingHours,consumedHours),
            new HorizontalLayout(cancelButton, addMoreButton, saveButton)
        ));
        binder = new Binder<>();
        binder.forField(date).bind(TicketConsumptionDto::getDate, TicketConsumptionDto::setDate);
        binder.forField(ticketDtoComboBox).bind(TicketConsumptionDto::getTicketDto, TicketConsumptionDto::setTicketDto);
        binder.forField(consumedHours).withValidator(value -> {
                    TicketDto bean = ticketDtoComboBox.getValue();
                    if (bean == null) return false; // avoid null issues

                    Double remaining = bean.getRemainingHours();
                    if (remaining == null || value == null) return true;

                    return value <= remaining;
                }, "Consumed hours cannot exceed remaining hours")
                .bind(TicketConsumptionDto::getConsumedHours, TicketConsumptionDto::setConsumedHours);


    }

    public void initListeners(){
        openDialog.addClickListener(e->{
           if(Objects.nonNull(dialog)){
               dialog.open();
               binder.setBean(new TicketConsumptionDto());
           }
        });

        cancelButton.addClickListener(e->{
           if(Objects.nonNull(dialog) && dialog.isOpened()){
               dialog.close();;
           }
        });

        saveButton.addClickListener(e->{
           if(Objects.nonNull(dialog)){
               TicketConsumptionDto bean = binder.getBean();
               TicketDto ticketDto = ticketDtoComboBox.getValue();
               ticketDto.setConsumedHours(ticketDto.getConsumedHours()+ bean.getConsumedHours());
               bean.setTicketDto(ticketDto);
               eventBus.fire(ticketDto);
               presenter.saveTicketConsumption(bean);
               refreshGrid(bean);
               refreshRemainHours();
               dialog.close();
           }
        });

        addMoreButton.addClickListener(e->{
            if(Objects.nonNull(dialog)){
                TicketConsumptionDto bean = binder.getBean();
                TicketDto ticketDto = ticketDtoComboBox.getValue();
                ticketDto.setConsumedHours(ticketDto.getConsumedHours()+ bean.getConsumedHours());
                bean.setTicketDto(ticketDto);
                eventBus.fire(ticketDto);
                presenter.saveTicketConsumption(bean);
                refreshGrid(bean);
                refreshRemainHours();
            }
        });

        ticketDtoComboBox.addValueChangeListener(e->{
            TicketDto ticketDto = e.getValue();
            remainingHours.setValue(ticketDto.getRemainingHours());
        });
    }

    public void initData(){
        initGridData();
    }

    public void initGridData(){
        if(Objects.nonNull(ticketConsumptionDtoGrid)){
            List<TicketConsumptionDto> ticketConsumptionDtos = new ArrayList<>();
            ticketConsumptionDtos.addAll(presenter.getAllTicketConsumptionDtos());
            ticketConsumptionDtoGridListDataView = ticketConsumptionDtoGrid.setItems(ticketConsumptionDtos);
        }
    }

    public void refreshGrid(TicketConsumptionDto ticketConsumptionDto){
        if(Objects.nonNull(ticketConsumptionDtoGridListDataView) && Objects.nonNull(ticketConsumptionDto)){
            ticketConsumptionDtoGridListDataView.addItem(ticketConsumptionDto);
            ticketConsumptionDtoGridListDataView.refreshAll();
        }else{
            initGridData();
        }
    }


    public void initGrid(){
        ticketConsumptionDtoGrid = new Grid<>();
        ticketConsumptionDtoGrid.addColumn(TicketConsumptionDto::getDate).setHeader("Date");
        ticketConsumptionDtoGrid.addColumn(t->getFullTicketNumber(t.getTicketDto())).setHeader("Ticket Number");
        ticketConsumptionDtoGrid.addColumn(TicketConsumptionDto::getConsumedHours).setHeader("Consumed Hrs");
        ticketConsumptionDtoGrid.addThemeVariants(GridVariant.LUMO_ROW_STRIPES);
    }



    private String getFullTicketNumber(TicketDto ticketDto){
        String number = ticketDto.getTicketNo();
        String shortName = (Objects.nonNull(ticketDto.getProjectDto())
                && Objects.nonNull(ticketDto.getProjectDto().getShortName()))
                ? ticketDto.getProjectDto().getShortName(): StringUtils.EMPTY;
        return shortName+"-"+number;
    }

    public void refreshRemainHours(){
        if(Objects.nonNull(remainingHours)){
            TicketDto ticketDto = ticketDtoComboBox.getValue();
            remainingHours.setValue(ticketDto.getRemainingHours());
        }
    }

}
