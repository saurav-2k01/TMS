package com.masti.modules.ticket;


import com.masti.commons.AbstractGridFilter;
import com.masti.commons.dtos.TicketDto;
import com.vaadin.flow.component.grid.dataview.GridListDataView;

import java.util.*;
import java.util.function.Consumer;

public class TicketFilter extends AbstractGridFilter<TicketDto> {
    private String ticketNo;
    private String name;
    private String shortName;

    public TicketFilter(GridListDataView<TicketDto> dataView) {
        super(dataView);
    }

    public void setTicketNo(String ticketNo) {
        this.ticketNo = ticketNo;
        this.dataView.refreshAll();
    }

    public void setName(String name) {
        this.name = name;
        this.dataView.refreshAll();
    }

    public void setShortName(String shortName) {
        this.shortName = shortName;
        this.dataView.refreshAll();
    }

    @Override
    public boolean test(TicketDto ticketDto) {
        if (Objects.isNull(ticketDto) || Objects.isNull(ticketDto.getProjectDto())) return false;
        return  matches(ticketDto.getTicketNo(), ticketNo)
                && matches(ticketDto.getProjectDto().getName(), name)
                && matches(ticketDto.getProjectDto().getShortName(), shortName);
    }

}
