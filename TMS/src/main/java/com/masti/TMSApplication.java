package com.masti;

import com.vaadin.flow.component.page.AppShellConfigurator;
import com.vaadin.flow.theme.Theme;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@Theme("mytheme")
@SpringBootApplication
public class TMSApplication implements AppShellConfigurator{
    public static void main(String[] args) {
        SpringApplication.run(TMSApplication.class, args);
    }
}