package com.mogu.benri;

import com.mogu.benri.exceptions.NoExistCommandType;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.shape.Rectangle;
import javafx.stage.Screen;

import java.io.File;
import java.nio.file.Files;
import java.util.Objects;

public class BL_Controller {

    public File file;

    private final Image FILE_IMAGE = new Image(Objects.requireNonNull(getClass().getResource("/file.png")).toString());
    private final Image FOLDER_IMAGE = new Image(Objects.requireNonNull(getClass().getResource("/folder.png")).toString());

    public static final double ALERT_Y_POS = Screen.getPrimary().getBounds().getHeight() / 2 - 100;

    @FXML
    Rectangle drag_here;
    @FXML
    ImageView file_icon;
    @FXML
    Label file_name;
    @FXML
    TextField text_input;

    @FXML
    private void DragOver(DragEvent event) {
        Dragboard db = event.getDragboard();
        if (event.getGestureSource() != drag_here && db.hasFiles()) {
            event.acceptTransferModes(TransferMode.COPY);
        }
        event.consume();
    }

    @FXML
    private void DragDropped(DragEvent event) {
        Dragboard db = event.getDragboard();
        if (db.hasFiles()) {
            file = db.getFiles().getFirst();
            if (Files.isDirectory(file.toPath())) {
                file_icon.setImage(FOLDER_IMAGE);
                file_name.setText(file.getName());
            } else {
                file_icon.setImage(FILE_IMAGE);
                file_name.setText(file.getName());
            }
            event.setDropCompleted(true);
        } else {
            event.setDropCompleted(false);
        }
        event.consume();
    }

    @FXML
    private void pressEnter() {
        if (text_input.getText() != null) {
            try {
                BL_ContextAnalyzer.Analyze(text_input.getText());
            } catch (NoExistCommandType e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setHeaderText(null);
                alert.setContentText("このコマンドは存在しません！");
                alert.show();
                alert.setY(ALERT_Y_POS);
            }
        }
    }
}

