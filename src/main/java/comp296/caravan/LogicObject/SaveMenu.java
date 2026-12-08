package comp296.caravan.LogicObject;

import comp296.caravan.DataStructure.SortedLinkedList;
import comp296.caravan.DataAccess.Save_DAO;

public class SaveMenu {
    private static Save_DAO saveDAO = new Save_DAO();

    private SortedLinkedList<Save> saves = new SortedLinkedList<Save>();
    private Save saveSelected;
    private SortedLinkedList<GameRecord> games = new SortedLinkedList<GameRecord>();

    public SaveMenu() {
        saves = saveDAO.readAll();
        
    }
//Accessors:
    public SortedLinkedList<Save> getSaves() {  return saves; }

    public SortedLinkedList<GameRecord> getGames() { return games; }

//Save Menu Logic Methods:
    public void deleteSelected() {
        updateSelected();
        saveDAO.delete(saveSelected);
        //Delete from linked list!
    }
    public void loadSelected() {
        updateSelected();
        
    }

//Helpers:
    private void updateSelected() {

        for(int nav = 0; nav < saves.size(); nav++) {

            Save current = saves.get(nav);
            if(current.isSelected()) {
                saveSelected = saves.get(nav);
            }
        }
    }
}
