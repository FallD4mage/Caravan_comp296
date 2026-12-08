package comp296.caravan.GraphicObject;

import comp296.caravan.LogicObject.*;

import javafx.fxml.FXML;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableCell;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.util.Objects;

import javafx.scene.layout.VBox;
import javafx.fxml.FXMLLoader;
import java.io.IOException;

import javafx.beans.value.ChangeListener;
import javafx.scene.control.Label;

public class Track_UI {
    private Track track;
    private ObservableList<TrackRow> trackObservable;
    //Table:
    @FXML private TableView<TrackRow> Table;
        @FXML private TableColumn<TrackRow, String> primaryCol;
        @FXML private TableColumn<TrackRow, TrackRow> detailsCol;

    @FXML private void initialize() {
        Table.getSelectionModel().selectedItemProperty().addListener((observable, oldRow, newRow) -> {
            if(oldRow != null) {
                oldRow.setSelected(false);
            }
            if(newRow != null) {
                newRow.setSelected(true);
            }
        });
        primaryCol.setCellValueFactory(cellData -> cellData.getValue().primaryProperty());
        primaryCol.setCellFactory(column -> new TableCell<>() {
            private final ImageView imageView = new ImageView();
            {
                imageView.setFitWidth(100);
                imageView.setFitHeight(100);
                imageView.setPreserveRatio(true);
            }
            @Override protected void updateItem(String imagePath, boolean empty) {
                super.updateItem(imagePath, empty);
                if(empty || imagePath == null) {
                    setGraphic(null);
                } else if(imagePath.isEmpty()) {
                    setGraphic(null);
                } else {
                    Image image = new Image(Objects.requireNonNull(getClass().getResourceAsStream(imagePath)));
                    imageView.setImage(image);
                    setGraphic(imageView);
                }
            }
        });
        detailsCol.setCellValueFactory(cellData -> new ReadOnlyObjectWrapper<>(cellData.getValue()));
        detailsCol.setCellFactory(column -> new TableCell<>() {
            private TrackRow displayedRow;
            private VBox root;

            private Label label;
            private final ChangeListener<String> labelListener = (observable, oldString, newString) -> label.setText(newString);
            private ImageView viewSecondary;
            private final ChangeListener<String> secondaryListener = (observable, oldPath, newPath) -> viewSecondary.setImage(imageFor(newPath));
            private ImageView viewTertiary;
            private final ChangeListener<String> tertiaryListener = (observable, oldPath, newPath) -> viewTertiary.setImage(imageFor(newPath));
            {
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/comp296/caravan/DetailColumn.fxml"));
                    root = loader.load();
                    label = (Label) loader.getNamespace().get("label");
                    viewSecondary = (ImageView) loader.getNamespace().get("viewSecondary");
                    viewTertiary = (ImageView) loader.getNamespace().get("viewTertiary");
                } catch(IOException e) {
                    throw new RuntimeException(e);
                }
            }
            @Override protected void updateItem(TrackRow trackRow, boolean empty) {
                super.updateItem(trackRow, empty);
                if(displayedRow != null) {
                    displayedRow.detailsProperty().removeListener(labelListener);
                    displayedRow.secondaryProperty().removeListener(secondaryListener);
                    displayedRow.tertiaryProperty().removeListener(tertiaryListener);
                }
                displayedRow = null;
                if(empty || trackRow == null) {
                    setGraphic(null);
                } else {
                    displayedRow = trackRow;
                    label.setText(trackRow.getDetails());
                    viewSecondary.setImage(imageFor(trackRow.getSecondaryImage()));
                    viewTertiary.setImage(imageFor(trackRow.getTertiaryImage()));

                    trackRow.detailsProperty().addListener(labelListener);
                    trackRow.secondaryProperty().addListener(secondaryListener);
                    trackRow.tertiaryProperty().addListener(tertiaryListener);

                    setGraphic(root);
                }
            }
        });
    }
    public void initData(Track track) {
        this.track = track;
        populate();
    }
//Helpers:
    public void populate() {
        trackObservable = FXCollections.observableArrayList(track.getCards());
        Table.setItems(trackObservable);
    }
    private Image imageFor(String path) {
        return new Image(getClass().getResource(path).toString());
    }
}