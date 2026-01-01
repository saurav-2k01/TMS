package com.masti.commons.components;

import com.vaadin.flow.component.Unit;
import com.vaadin.flow.component.html.NativeLabel;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.progressbar.ProgressBar;

public class CustomProgressBar extends VerticalLayout {
    private final NativeLabel headerLabel;
    private final NativeLabel headerValue;
    private final NativeLabel leftLabel;
    private final NativeLabel leftValue;
    private final NativeLabel rightLabel;
    private final NativeLabel rightValue;
    private final ProgressBar progressBar = new ProgressBar();

    public CustomProgressBar(String headerLabel, String leftLabel, String rightLabel){
        this.headerLabel = new NativeLabel(headerLabel+":");
        this.headerValue = new NativeLabel();
        this.leftLabel = new NativeLabel(leftLabel+":");
        this.leftValue = new NativeLabel();
        this.rightLabel = new NativeLabel(rightLabel+":");
        this.rightValue = new NativeLabel();
        init();
    }

    public void init(){
        headerLabel.setWidth(null);
        headerValue.setWidth(null);;
        leftLabel.setWidth(null);
        leftValue.setWidth(null);
        rightLabel.setWidth(null);
        rightValue.setWidth(null);

        progressBar.setWidthFull();
        add(new HorizontalLayout(headerLabel, headerValue));
        add(progressBar);
        HorizontalLayout leftLayout = new HorizontalLayout(leftLabel, leftValue);
        HorizontalLayout rightLayout = new HorizontalLayout(rightLabel, rightValue);
        leftLayout.setWidthFull();
        rightLayout.setWidthFull();
        HorizontalLayout combinedLayout = new HorizontalLayout(leftLayout, rightLayout);
        combinedLayout.setWidthFull();
        add(combinedLayout);
        setSpacing(false);
        setPadding(false);
    }

    public void setValues(final double maxValue, final double value, String unit){
        progressBar.setMin(0);
        progressBar.setMax(maxValue);
        progressBar.setValue(value);
        progressBar.setHeight(1, Unit.REM);
        headerValue.setText(maxValue+" "+unit);
        leftValue.setText(value+" "+unit);
        rightValue.setText((maxValue-value)+" "+unit);
    }
}
