package com.example.practicdsharov.Controller.Admin.ModalControllers;

import com.example.practicdsharov.Controller.Admin.TeachersController;
import com.example.practicdsharov.Entities.Subject;
import com.example.practicdsharov.Entities.Teacher;
import com.example.practicdsharov.Interfaces.ISubjectRepository;
import com.example.practicdsharov.Interfaces.ITeacherRepository;
import com.example.practicdsharov.Interfaces.ITeacherSubjectRepository;
import com.example.practicdsharov.Repositories.SubjectRepository;
import com.example.practicdsharov.Repositories.TeacherRepository;
import com.example.practicdsharov.Repositories.TeacherSubjectRepository;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.util.List;

public final class AddTeacherToSubjectController {
    public AddTeacherToSubjectController() {}

    private final ITeacherSubjectRepository tsRepository = new TeacherSubjectRepository();
    private final ITeacherRepository tRepository = new TeacherRepository();
    private final ISubjectRepository sRepository = new SubjectRepository();

    private TeachersController parent;

    @FXML
    private ChoiceBox<Subject> teachersubject_selectSubjectBtn;

    @FXML
    private ChoiceBox<Teacher> teachersubject_selectTeacherBtn;

    @FXML
    private Label addteachersubject_errorLabel;

    @FXML
    private Button addteachersubject_submitBtn;

    @FXML
    private Button addteachersubject_cancelBtn;

    public void setParent(TeachersController parent) {
        this.parent = parent;
    }

    public void initialize() {
        addteachersubject_cancelBtn.setOnAction(_ -> close());

        loadTeachers();

        teachersubject_selectTeacherBtn.getSelectionModel().selectedItemProperty().addListener((_, _, newTeacher) -> {
            if(newTeacher != null) {
                loadUnassignedSubjects();
            }
        });

        addteachersubject_submitBtn.setOnAction(_ -> {
            if(save()) {
                if(parent != null) {
                    parent.loadTeacherSubjects();
                }
                close();
            }
        });
    }

    private void loadTeachers() {
        List<Teacher> teachers = tRepository.getAllTeachers();
        teachersubject_selectTeacherBtn.setItems(FXCollections.observableArrayList(teachers));

        teachersubject_selectTeacherBtn.setConverter(new StringConverter<>() {
            @Override
            public String toString(Teacher t) {
                return t == null ? "" : t.getFirstName() + " " + t.getLastName();
            }

            @Override
            public Teacher fromString(String s) {
                return null;
            }
        });
    }

    private void loadUnassignedSubjects() {
        List<Subject> subjects = sRepository.getAllUnassignedSubjects();

        teachersubject_selectSubjectBtn.setItems(FXCollections.observableArrayList(subjects));
    }

    private boolean save() {
        addteachersubject_errorLabel.setVisible(false);

        Teacher teacher = teachersubject_selectTeacherBtn.getValue();
        Subject subject = teachersubject_selectSubjectBtn.getValue();

        if (teacher == null) {
            addteachersubject_errorLabel.setText("You must select a lecturer");
            addteachersubject_errorLabel.setVisible(true);
            return false;
        }
        if(subject == null) {
            addteachersubject_errorLabel.setText("You must select a subject");
            addteachersubject_errorLabel.setVisible(true);
            return false;
        }

        boolean success = tsRepository.addTeacherSubject(teacher.getUserID(), subject.getId());

        if(!success) {
            addteachersubject_errorLabel.setText("Unable to assign a teacher");
            addteachersubject_errorLabel.setVisible(true);
            return false;
        }

        return true;
    }

    private void close() {
        ((Stage) addteachersubject_cancelBtn.getScene().getWindow()).close();
    }
}
