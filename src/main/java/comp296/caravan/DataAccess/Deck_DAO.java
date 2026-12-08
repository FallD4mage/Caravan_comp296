package comp296.caravan.DataAccess;

import comp296.caravan.LogicObject.*;
import comp296.caravan.DataStructure.SortedLinkedList;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Deck_DAO implements DataAccessInterface<Deck> {
    private String SQL;

    public Deck_DAO() {
        SQL = "";
    }
    @Override public void write(Deck deck) {
        try(Connection connection = DriverManager.getConnection(URL);)
        {
            SQL = "INSERT INTO deck (PK_deck, FK_save, holder) VALUES ('"+deck.getID()+"', '"+deck.getSaveID()+"', '"+deck.isPlayer()+"');";
            try(Statement statement = connection.createStatement();) {
                statement.executeUpdate(SQL);
            }
            SortedLinkedList<Card> cardsMaster = deck.getCardsMaster();
            for(int nav = 0; nav < cardsMaster.size(); nav++) {
                Card card = cardsMaster.get(nav);
                SQL = "INSERT INTO cardReal (PK_card, FK_cardMaster, FK_deck, active) VALUES ('"+card.getID()+"', "+card.getMasterID()+", '"+deck.getID()+"', '"+card.isActive()+"');";
                try(Statement statement = connection.createStatement();) {
                    statement.executeUpdate(SQL);
                }
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
    @Override public Deck read(Deck deck) { //Will need update?
        Deck result = null;
        try(Connection connection = DriverManager.getConnection(URL);)
        {
            SQL = "SELECT * FROM deck WHERE FK_save = '"+deck.getSaveID()+"' AND holder = '"+deck.isPlayer()+"';";
            try(Statement statement = connection.createStatement();) {
                try(ResultSet resultSet = statement.executeQuery(SQL);) {
                    result = new Deck(resultSet.getString("PK_deck"), resultSet.getString("FK_save"), resultSet.getBoolean("holder"));
                }
            }
            SQL = "SELECT * FROM cardReal WHERE FK_deck = '"+result.getID()+"';";
            try(Statement statement = connection.createStatement();) {
                try(ResultSet resultSet = statement.executeQuery(SQL);) {
                    while(resultSet.next()) {
                        Card card = new Card(resultSet.getString("PK_cardReal"), resultSet.getInt("FK_cardMaster"));
                        result.addCardMaster(card);
                        if(resultSet.getBoolean("active")) {
                            result.addCardReal(card);
                        }
                    }
                }
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return result;
    }
    @Override public void update(Deck deck) {
        try(Connection connection = DriverManager.getConnection(URL);)
        {
            //!
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
    @Override public void delete(Deck deck) {
        try(Connection connection = DriverManager.getConnection(URL);)
        {
            SQL = "DELETE FROM cardReal WHERE FK_deck = '"+deck.getID()+"';";
            try(Statement statement = connection.createStatement();) {
                statement.executeUpdate(SQL);
            }
            SQL = "DELETE FROM deck WHERE FK_save = '"+deck.getSaveID()+"' AND holder = '"+deck.isPlayer()+"';";
            try(Statement statement = connection.createStatement();) {
                statement.executeUpdate(SQL);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
}