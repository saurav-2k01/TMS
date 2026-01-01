package com.masti.commons.components;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.grid.dataview.GridListDataView;
import com.vaadin.flow.component.html.NativeLabel;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.textfield.TextFieldVariant;
import com.vaadin.flow.data.value.ValueChangeMode;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;

public class GenericFilter<T> {

    private final GridListDataView<T> dataView;
    private final Map<String, String> filters = new HashMap<>();
    private final Map<String, Function<T, String>> fieldExtractors;

    public GenericFilter(GridListDataView<T> dataView,
                         Map<String, Function<T, String>> fieldExtractors) {
        this.dataView = dataView;
        this.fieldExtractors = fieldExtractors;
        this.dataView.addFilter(this::test);
    }

    public void setFilter(String fieldName, String value) {
        filters.put(fieldName, value);
        dataView.refreshAll();
    }

    private boolean test(T item) {
        return filters.entrySet().stream()
                .allMatch(entry -> {
                    String filterValue = entry.getValue();
                    Function<T, String> extractor = fieldExtractors.get(entry.getKey());
                    String itemValue = extractor.apply(item);

                    if (filterValue == null || filterValue.isEmpty()) return true;
                    return itemValue != null &&
                            itemValue.toLowerCase().contains(filterValue.toLowerCase());
                });
    }

    private Component createGenericFilterHeader(String labelText, Consumer<String> onValueChanged) {
        NativeLabel label = new NativeLabel(labelText);
        label.getStyle().set("padding-top", "var(--lumo-space-m)")
                .set("font-size", "var(--lumo-font-size-xs)");

        TextField textField = new TextField();
        textField.setValueChangeMode(ValueChangeMode.EAGER);
        textField.setClearButtonVisible(true);
        textField.addThemeVariants(TextFieldVariant.LUMO_SMALL);
        textField.setWidthFull();

        textField.addValueChangeListener(e ->
                onValueChanged.accept(e.getValue())
        );

        VerticalLayout layout = new VerticalLayout(label, textField);
        layout.getThemeList().clear();
        layout.getThemeList().add("spacing-xs");
        return layout;
    }
}

