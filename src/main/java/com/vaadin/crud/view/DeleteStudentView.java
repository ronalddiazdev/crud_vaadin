package com.vaadin.crud.view;

import java.util.List;
import java.util.Set;

import com.vaadin.crud.entity.Student;
import com.vaadin.crud.service.StudentService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.notification.Notification.Position;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "delete-student")
@PageTitle("Eliminar Estudiante")
public class DeleteStudentView extends VerticalLayout{

    private final StudentService studentService;

    private Grid<Student> grid;
    private Set<Student> studentSelected;
    private Button deleteButton;
    private Button cancelButton;

    public DeleteStudentView(StudentService studentService) {

        this.studentService = studentService;

        setSizeFull();
        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);

        createInstanceObject();

        add(grid, createButtonLayout());

        loadStudents();
    }

    public void createInstanceObject() {
        
        this.deleteButton = new Button("Eliminar");
        this.cancelButton = new Button("Cancelar");
        configureButtons();


        this.grid = new Grid<>(Student.class, false);
        configureGrid();
    }

    public HorizontalLayout createButtonLayout(){
        return new HorizontalLayout(deleteButton, cancelButton);
    }

    public void configureButtons(){
        this.deleteButton.addClickListener(e -> deleteStudentSelected());
        this.cancelButton.addClickListener(e -> closeView());
    }

    public void configureGrid(){

        grid.setSelectionMode(Grid.SelectionMode.MULTI);

       
        grid.addColumn(Student::getName).setHeader("Nombre");
        grid.addColumn(Student::getLastName).setHeader("Apellido");
        grid.addColumn(Student::getAge).setHeader("Edad");
        grid.addColumn(Student::getEmail).setHeader("Email");
        grid.addColumn(Student::getAddress).setHeader("Dirección");
        grid.addColumn(Student::getStatus).setHeader("Estado");

        grid.addComponentColumn(student -> {   

            Icon icon; 

            if(student.getStatus().getName().equals("Activo")){
                icon = VaadinIcon.CIRCLE.create();
                icon.setColor("green");
            }else if (student.getStatus().getName().equals("Inactivo")){
                icon = VaadinIcon.CIRCLE.create();
                icon.setColor("red");
            }else{
                icon = VaadinIcon.CIRCLE.create();
                icon.setColor("yellow");
            }    

            return icon;
        });

        grid.getColumns().forEach(col -> col.setAutoWidth(true));

         grid.addSelectionListener(e -> {
            studentSelected = e.getAllSelectedItems();
        });
        
    }

    public void loadStudents(){
        grid.setItems(studentService.findAll()); 
    }
    
    public void closeView(){
        getUI().ifPresent(ui -> ui.navigate(""));
    }

    public void deleteStudentSelected(){
        
        studentService.deleteAll(studentSelected);
        loadStudents();

        Notification notification = new Notification("Estudiantes eliminados correctamente");
        notification.addThemeVariants(NotificationVariant.LUMO_SUCCESS);
        notification.setPosition(Position.BOTTOM_END);
        notification.setDuration(5000);
        notification.open();

    }



}
