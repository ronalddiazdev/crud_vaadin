package com.vaadin.crud.view;

import java.util.List;

import com.vaadin.crud.entity.Status;
import com.vaadin.crud.entity.Student;
import com.vaadin.crud.service.StatusService;
import com.vaadin.crud.service.StudentService;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.HasValue;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.notification.Notification.Position;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.BeanValidationBinder;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationException;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "add-student")
@PageTitle("Agregar Estudiante")
public class AddStudentView extends VerticalLayout{

    private final StatusService statusService;
    private final StudentService studentService;

    private TextField name;
    private TextField lastName;
    private TextField age;
    private TextField email;
    private TextField address;
    private ComboBox<Status> status;
    private LogoLayout logoLayout;

    private Button saveButton;
    private Button cancelButton;

    private Binder<Student> binder;
    private Student student;


    public AddStudentView(StatusService statusService, StudentService studentService){

        this.statusService = statusService;
        this.studentService = studentService;

        setSizeFull();
        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);

        createVariables();
        loadStatus();
        configureBinder();

        add(logoLayout);
        add(createFormLayout());
    }

    private void configureBinder() {
        student = new Student();
        binder = new BeanValidationBinder<Student>(Student.class);
        binder.bindInstanceFields(this);
    }

    private Component createFormLayout() {
        FormLayout formLayout = new FormLayout();

        formLayout.add(name, lastName, age, email, address, status, createButtonLayout());
        //formLayout.setColspan(name, 2);

        return formLayout;
    }

    private HorizontalLayout createButtonLayout() {
        
        saveButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        cancelButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY);

        cancelButton.addClickListener(e -> closeView()); 
        saveButton.addClickListener(e -> saveStudent());

        return new HorizontalLayout(saveButton, cancelButton);
    }

    private void closeView() {
        getUI().ifPresent(ui -> ui.navigate(""));
    }

    private void saveStudent() {

        try {
            binder.writeBean(student);
            studentService.save(student);
            clearFields();
            
            Notification notification = new Notification("Estudiante guardado correctamente");
            notification.addThemeVariants(NotificationVariant.LUMO_SUCCESS);
            notification.setPosition(Position.BOTTOM_END);
            notification.setDuration(5000);
            notification.open();

            //closeView();
        } catch (ValidationException e) {
            e.printStackTrace();
        }

    }

    private void clearFields() {
        student = new Student();
        binder.getFields().forEach(HasValue::clear);
    }

    public void createVariables(){
        name = new TextField("Nombre");
        lastName = new TextField("Apellido");
        age = new TextField("Edad");
        email = new TextField("Email");
        address = new TextField("Dirección");
        status = new ComboBox<>("Estado");

        logoLayout = new LogoLayout();

        saveButton = new Button("Guardar");
        cancelButton = new Button("Cancelar");   
    }

    public void loadStatus(){
        List<Status> statusList = statusService.findAll();
        status.setItems(statusList);
        status.setValue(statusList.get(0));
        status.setItemLabelGenerator(Status::getName);
    }



}
