package com.masti.commons;

import com.vaadin.flow.component.grid.dataview.GridListDataView;

public interface GridFilter<T> {
    boolean test(T t);
    default boolean matches(String value, String searchTerm) {
        return searchTerm == null || searchTerm.isEmpty()
                || value.toLowerCase().contains(searchTerm.toLowerCase());
    }

}
