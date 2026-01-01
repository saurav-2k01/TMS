package com.masti.modules;

import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.Scroller;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;
import com.vaadin.flow.theme.lumo.LumoUtility;


public class HomeView  extends AppLayout {

        public HomeView() {
            DrawerToggle toggle = new DrawerToggle();

            H1 title = new H1("TMS");
            title.getStyle().set("font-size", "var(--lumo-font-size-l)")
                    .set("margin", "0");

            SideNav nav = getSideNav();

            Scroller scroller = new Scroller(nav);
            scroller.setClassName(LumoUtility.Padding.SMALL);

            addToDrawer(scroller);
            addToNavbar(toggle, title);
        }

    private SideNav getSideNav() {
        SideNav sideNav = new SideNav();
        sideNav.addItem(
                new SideNavItem("Activity", "/activities",
                        VaadinIcon.DASHBOARD.create()),
                new SideNavItem("Project", "/projects", VaadinIcon.TASKS.create()),
                new SideNavItem("Ticket", "/tickets",
                        VaadinIcon.TICKET.create()));
        return sideNav;
    }

}
