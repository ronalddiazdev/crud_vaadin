package com.vaadin.crud.view;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Main;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.theme.lumo.Lumo;

import java.text.MessageFormat;

import com.vaadin.crud.entity.Student;
import com.vaadin.crud.service.StudentService;

@PageTitle("Inicio")
@Route
public class MainView extends VerticalLayout {

    private final StudentService studentService;
    private Grid<Student> grid;
    private LogoLayout logoLayout;
    private TextField filterField;
    private Checkbox themeToggleCheckbox;
    private static boolean isChecked;

    public MainView(StudentService studentService) {

        this.studentService = studentService;

        setSizeFull();
        setAlignItems(Alignment.CENTER);

        createInstanceObject();
        loadStudents(null);

        add(logoLayout, createToolBar(), grid);
    }

    private void createInstanceObject() {
        this.logoLayout = new LogoLayout();

        this.grid = new Grid<>(Student.class, false);
        configureGrid();

        this.filterField = new TextField();
        createToolBar();
    }

    private HorizontalLayout createToolBar() {

        this.filterField.setPlaceholder("Filtar por nombre");
        this.filterField.setClearButtonVisible(true);
        this.filterField.setValueChangeMode(ValueChangeMode.LAZY);
        this.filterField.addValueChangeListener(e -> loadStudents(e.getValue()));

        Button addStudentButton = new Button("Agregar Estudiante");
        Button deleteStudentButton = new Button("Eliminar Estudiante");

        addStudentButton.addClickListener(e -> {
            getUI().ifPresent(ui -> ui.navigate("add-student"));
        });

        deleteStudentButton.addClickListener(e -> {
            getUI().ifPresent(ui -> ui.navigate("delete-student"));
        });

        return new HorizontalLayout(filterField, addStudentButton, deleteStudentButton, createToggle());
    }

    private void loadStudents(String filterText) {

        if (filterText == null || filterText.isEmpty()) {
            grid.setItems(studentService.findAll());
        } else {
            grid.setItems(studentService.findByName(filterText));
        }
    }

    public void configureGrid() {

        grid.addColumn(Student::getName).setHeader("Nombre");
        grid.addColumn(Student::getLastName).setHeader("Apellido");
        grid.addColumn(Student::getAge).setHeader("Edad");
        grid.addColumn(Student::getEmail).setHeader("Email");
        grid.addColumn(Student::getAddress).setHeader("Dirección");
        grid.addColumn(Student::getStatus).setHeader("Estado");

        grid.addComponentColumn(student -> {

            Icon icon;

            if (student.getStatus().getName().equals("Activo")) {
                icon = VaadinIcon.CIRCLE.create();
                icon.setColor("green");
            } else if (student.getStatus().getName().equals("Inactivo")) {
                icon = VaadinIcon.CIRCLE.create();
                icon.setColor("red");
            } else {
                icon = VaadinIcon.CIRCLE.create();
                icon.setColor("yellow");
            }

            return icon;
        });

        grid.getColumns().forEach(col -> col.setAutoWidth(true));
    }

    public Checkbox createToggle() {
        themeToggleCheckbox = new Checkbox("Modo Oscuro");
        themeToggleCheckbox.setValue(isChecked);

        themeToggleCheckbox.addValueChangeListener(e -> {
            MainView.isChecked = !isChecked;
            setTheme(isChecked);
        });

        return themeToggleCheckbox;
    }

    public void setTheme(boolean dark) {

        System.out.println(dark);
        if (dark) {
            UI.getCurrent().getElement().setAttribute("theme", "dark");
        } else {
            UI.getCurrent().getElement().removeAttribute("theme");
        }
    }

}
