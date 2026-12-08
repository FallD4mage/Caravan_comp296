package comp296.caravan.GraphicObject;

import comp296.caravan.LogicObject.*;

import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableCell;
import javafx.scene.control.CheckBox;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.geometry.Pos;

public class SaveMenu_UI {
    private SaveMenu menu;
    private ObservableList<Save> savesObservable;
    private ObservableList<GameRecord> gamesObservable;
    private final ToggleGroup toggleGroup = new ToggleGroup();
    //Tables:
    @FXML private TableView<Save> SaveTable;
        @FXML private TableColumn<Save, String> S_nameCol;
        @FXML private TableColumn<Save, String> S_dateCol;
        @FXML private TableColumn<Save, Number> S_countCol;
        @FXML private TableColumn<Save, Boolean> activeCol;
        @FXML private TableColumn<Save, Void> selectCol;
    @FXML private TableView<GameRecord> GameTable;
        @FXML private TableColumn<GameRecord, Number> G_numberCol;
        @FXML private TableColumn<GameRecord, String> G_dateCol;
        @FXML private TableColumn<GameRecord, Number> G_countCol;
        @FXML private TableColumn<GameRecord, Boolean> outcomeCol;

    @FXML private void initialize() {
        S_nameCol.setCellValueFactory(cellData -> cellData.getValue().nameProperty());
        S_dateCol.setCellValueFactory(cellData -> cellData.getValue().dateProperty());
        S_countCol.setCellValueFactory(cellData -> cellData.getValue().countProperty());

        activeCol.setCellValueFactory(cellData -> cellData.getValue().activeProperty());
        activeCol.setCellFactory(column -> new TableCell<Save, Boolean>() {
            private final CheckBox checkBox = new CheckBox();
            {
                checkBox.setMouseTransparent(true);
                checkBox.setFocusTraversable(false);
                setAlignment(Pos.CENTER);
            }
            @Override protected void updateItem(Boolean item, boolean empty) {
                super.updateItem(item, empty);
                if(empty || item == null) {
                    setGraphic(null);
                } else {
                    checkBox.setSelected(item);
                    setGraphic(checkBox);
                }
            }
        });
        selectCol.setCellFactory(column -> new TableCell<>() {
            private final RadioButton radioButton = new RadioButton();
            {
                radioButton.setToggleGroup(toggleGroup);
                setAlignment(Pos.CENTER);

                radioButton.setOnAction(event -> {
                    Save selectedSave = getTableView().getItems().get(getIndex());
                    for(Save save : getTableView().getItems()) {
                        save.setSelected(save == selectedSave);
                    }
                });
            }
            @Override protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if(empty) {
                    setGraphic(null);
                } else {
                    Save selectedSave = getTableView().getItems().get(getIndex());
                    radioButton.setSelected(selectedSave.isSelected());
                    setGraphic(radioButton);
                }
            }
        });
        G_numberCol.setCellValueFactory(cellData -> cellData.getValue().numberProperty());
        G_dateCol.setCellValueFactory(cellData -> cellData.getValue().dateProperty());
        G_countCol.setCellValueFactory(cellData -> cellData.getValue().countProperty());

        outcomeCol.setCellValueFactory(cellData -> cellData.getValue().outcomProperty());
        outcomeCol.setCellFactory(column -> new TableCell<GameRecord, Boolean>() {
            private final CheckBox checkBox = new CheckBox();
            {
                checkBox.setMouseTransparent(true);
                checkBox.setFocusTraversable(false);
                setAlignment(Pos.CENTER);
            }
            @Override protected void updateItem(Boolean item, boolean empty) {
                super.updateItem(item, empty);
                if(empty || item == null) {
                    setGraphic(null);
                } else {
                    checkBox.setSelected(item);
                    setGraphic(checkBox);
                }
            }
        });
        menu = new SaveMenu();
        populate();
    }
    @FXML private void handleSave() {

    }
    @FXML private void handleDeck() {
        //Implementation in progress!
    }
    @FXML private void handleLoad() {

    }
    @FXML private void handleCheck() {

    }
    @FXML private void handleDelete() {
        menu.deleteSelected();
        populate();
    }
//Table Helpers:
    private void populate() {
        savesObservable = FXCollections.observableArrayList(menu.getSaves());
        SaveTable.setItems(savesObservable);
        gamesObservable = FXCollections.observableArrayList(menu.getGames());
        GameTable.setItems(gamesObservable);
    }
}