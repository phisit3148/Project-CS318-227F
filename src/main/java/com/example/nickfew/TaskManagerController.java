package com.example.nickfew;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.HashMap;
import java.util.Map;

public class TaskManagerController {

    @FXML
    private TextField taskNameField;

    @FXML
    private TextField assigneeField;

    @FXML
    private ListView<Task> taskListView;

    private final ObservableList<Task> taskList = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        taskListView.setItems(taskList);
    }

    @FXML
    private void addTask() {
        String name = taskNameField.getText().trim();
        String assignee = assigneeField.getText().trim();

        if (name.isEmpty() || assignee.isEmpty()) {
            showAlert("ข้อมูลไม่ครบ", "กรุณากรอกชื่องานและผู้รับผิดชอบ");
            return;
        }

        taskList.add(new Task(name, assignee));
        taskNameField.clear();
        assigneeField.clear();
    }

    @FXML
    private void editTask() {
        Task task = taskListView.getSelectionModel().getSelectedItem();
        if (task == null) {
            showAlert("ไม่ได้เลือกงาน", "กรุณาเลือกงานที่ต้องการแก้ไข");
            return;
        }

        TextInputDialog dialog = new TextInputDialog(task.getName());
        dialog.setTitle("แก้ไขงาน");
        dialog.setHeaderText("แก้ไขชื่อ Task");
        dialog.setContentText("ชื่อใหม่:");
        dialog.showAndWait().ifPresent(task::setName);

        TextInputDialog dialog2 = new TextInputDialog(task.getAssignee());
        dialog2.setTitle("แก้ไขผู้รับผิดชอบ");
        dialog2.setHeaderText("แก้ไขผู้รับผิดชอบ");
        dialog2.setContentText("ชื่อใหม่:");
        dialog2.showAndWait().ifPresent(task::setAssignee);

        taskListView.refresh();
    }

    @FXML
    private void deleteTask() {
        Task task = taskListView.getSelectionModel().getSelectedItem();
        if (task == null) {
            showAlert("ไม่ได้เลือกงาน", "กรุณาเลือกงานที่จะลบ");
            return;
        }
        taskList.remove(task);
    }

    @FXML
    private void markDone() {
        Task task = taskListView.getSelectionModel().getSelectedItem();
        if (task == null) {
            showAlert("ไม่ได้เลือกงาน", "กรุณาเลือกงานที่จะ mark ว่าเสร็จ");
            return;
        }
        task.setDone(true);
        taskListView.refresh();
    }

    @FXML
    private void showSummary() {
        if (taskList.isEmpty()) {
            showAlert("Weekly Summary", "ยังไม่มีงานในระบบ");
            return;
        }

        Map<String, Integer> score = new HashMap<>();
        for (Task t : taskList) {
            if (t.isDone()) {
                score.put(t.getAssignee(),
                        score.getOrDefault(t.getAssignee(), 0) + 1);
            }
        }

        StringBuilder msg = new StringBuilder("คะแนนสะสม:\n");
        if (score.isEmpty()) {
            msg.append("ยังไม่มีงานที่ทำเสร็จ\n");
        } else {
            score.forEach((k, v) ->
                    msg.append(k).append(" : ").append(v).append(" งาน\n"));
        }

        showAlert("Weekly Summary", msg.toString());
    }

    private void showAlert(String title, String text) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(text);
        alert.showAndWait();
    }
}
