package com.masti.commons;

import com.vaadin.flow.component.grid.dataview.GridListDataView;


public abstract class AbstractGridFilter<T> implements GridFilter<T> {
        protected final GridListDataView<T> dataView;

        public AbstractGridFilter(GridListDataView<T> dataView){
            this.dataView = dataView;
            this.dataView.addFilter(this::test);
        }
}

