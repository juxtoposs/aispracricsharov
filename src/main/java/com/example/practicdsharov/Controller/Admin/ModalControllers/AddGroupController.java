package com.example.practicdsharov.Controller.Admin.ModalControllers;

import com.example.practicdsharov.Controller.Admin.GroupController;
import com.example.practicdsharov.Interfaces.IGroupRepository;
import com.example.practicdsharov.Repositories.GroupRepository;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public final class AddGroupController {
    public AddGroupController() {}

    private final IGroupRepository groupRepo = new GroupRepository();

    // Tėvinis langas yra student grupės main langas.
    private GroupController parent;

    public void setParent(GroupController parent) {
        this.parent = parent;
    }

    @FXML
    private TextField sgaddmodal_input;

    @FXML
    private Button sgadd_confirmBtn;

    @FXML
    private Button sgadd_cancelBtn;

    @FXML
    private Label sgaddgroup_error;

    public void initialize() {
        sgadd_confirmBtn.setOnAction(_ -> {
            if (save()) {
                if (parent != null) {
                    parent.loadGroups();
                }
                close();
            }
        });

        sgadd_cancelBtn.setOnAction(_ -> close());
    }

    private boolean save() {
        sgaddgroup_error.setVisible(false);
        String groupName = sgaddmodal_input.getText().trim();

        if (groupName.isEmpty()) {
            sgaddgroup_error.setText("The name of the group cannot be empty!");
            sgaddgroup_error.setVisible(true);
            return false;
        }

        if (!groupRepo.checkIfUnique(groupName)) {
            sgaddgroup_error.setText("Such a group already exists!");
            sgaddgroup_error.setVisible(true);
            return false;
        }

        return groupRepo.addGroup(groupName);
    }

    private void close() {
        ((Stage) sgadd_confirmBtn.getScene().getWindow()).close();
    }
}
