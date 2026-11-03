package comp296.caravan.DataAccess;

import comp296.caravan.LogicObject.*;
import comp296.caravan.DataStructure.LinkedListSorted;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Deck_DAO implements DataAccessInterface<Deck> {
    private String SQL;

    public Deck_DAO() throws SQLException {
        SQL = "";
    }
    @Override public void write(Deck deck) {
/* Old Version.
        SQL = "INSERT INTO deck (PK_deck, FK_save, holder, active) VALUES ('"+deck.getID()+"', '"+deck.getSaveID()+"', '"+deck.isPlayer()+"', '"+deck.isActive()+"');";
        statement = connection.createStatement();
        statement.executeUpdate(SQL);

        LinkedListSorted<Card> cardsMaster = deck.getCardsMaster();
        Card card;
        cardsMaster.resetHead();
        for(int nav=0; nav<cardsMaster.size(); nav++) {
            card = cardsMaster.getNext();
            SQL = "INSERT INTO cardReal (FK_cardMaster, FK_deck) VALUES ("+card.getMasterID()+", '"+deck.getID()+"');";
            statement = connection.createStatement();
            statement.executeUpdate(SQL);
        }
        statement.close();
*/
        SQL = "INSERT INTO deck (PK_deck, FK_save, holder, active) VALUES ('"+deck.getID()+"', '"+deck.getSaveID()+"', '"+deck.isPlayer()+"', '"+deck.isActive()+"');";
        try(Connection connection = DriverManager.getConnection(URL);
            Statement statement1 = connection.createStatement();)
        {
            statement1.executeUpdate(SQL);

            LinkedListSorted<Card> cardsMaster = deck.getCardsMaster();
            Card card;
            cardsMaster.resetHead();
            for(int nav=0; nav<cardsMaster.size(); nav++) {
                card = cardsMaster.getNext();
                SQL = "INSERT INTO cardReal (FK_cardMaster, FK_deck) VALUES ("+card.getMasterID()+", '"+deck.getID()+"');";
                try(Statement statement2 = connection.createStatement();)
                {
                    statement2.executeUpdate(SQL);
                }
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
    @Override public Deck read(Deck deck) {
/* Old Version.
        SQL = "SELECT * FROM deck WHERE FK_save = '"+deck.getSaveID()+"' AND holder = '"+deck.isPlayer()+"';";
        statement = connection.createStatement();
        resultSet = statement.executeQuery(SQL);

        Deck result = new Deck(resultSet.getString("PK_deck"), resultSet.getString("FK_save"), resultSet.getBoolean("holder"));
        Card card;

        SQL = "SELECT * FROM cardReal WHERE FK_deck = '"+result.getID()+"';";
        statement = connection.createStatement();
        resultSet = statement.executeQuery(SQL);
        do { //This is potentially problematic, but I think it's safe because deck builder logic will ensure that a deck always has at least 30 cards.
            card = new Card(resultSet.getString("PK_cardReal"), resultSet.getInt("FK_cardMaster"));
            result.addCardMaster(card);
            if(resultSet.getBoolean("active")){
                result.addCardReal(card);
            }
        } while(resultSet.next());
        resultSet.close();
        statement.close();
        return result;
*/
        Deck result = null;
        try(Connection connection = DriverManager.getConnection(URL);)
        {
            SQL = "SELECT * FROM deck WHERE FK_save = '"+deck.getSaveID()+"' AND holder = '"+deck.isPlayer()+"';";
            try(Statement statement = connection.createStatement();) {
                try(ResultSet resultSet = statement.executeQuery(SQL);) {
                    result = new Deck(resultSet.getString("PK_deck"), resultSet.getString("FK_save"), resultSet.getBoolean("holder"));
                }
            }
            Card card;
            SQL = "SELECT * FROM cardReal WHERE FK_deck = '"+result.getID()+"';";
            try(Statement statement = connection.createStatement();) {
                try(ResultSet resultSet = statement.executeQuery(SQL);) {
                    do { //This is potentially problematic, but I think it's safe because deck builder logic will ensure that a deck always has at least 30 cards.
                        card = new Card(resultSet.getString("PK_cardReal"), resultSet.getInt("FK_cardMaster"));
                        result.addCardMaster(card);
                        if(resultSet.getBoolean("active")){
                            result.addCardReal(card);
                        }
                    } while(resultSet.next());
                }
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return result;
    }
    @Override public void update(Deck deck) {
/* Old Version.
        SQL = "UPDATE deck SET active = '"+deck.isActive()+"' WHERE PK_deck = '"+deck.getID()+"';";
        statement = connection.createStatement();
        statement.executeUpdate(SQL);
        statement.close();
*/
        try(Connection connection = DriverManager.getConnection(URL);)
        {
            SQL = "UPDATE deck SET active = '"+deck.isActive()+"' WHERE PK_deck = '"+deck.getID()+"';";
            try(Statement statement = connection.createStatement();) {
                statement.executeUpdate(SQL);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
    @Override public void delete(Deck deck) {
/* Old Version.
        SQL = "DELETE FROM cardReal WHERE FK_deck = '"+deck.getID()+"';";
        statement = connection.createStatement();
        statement.executeUpdate(SQL);

        SQL = "DELETE FROM deck WHERE FK_save = '"+deck.getSaveID()+"' AND holder = '"+deck.isPlayer()+"';";
        statement = connection.createStatement();
        statement.executeUpdate(SQL);
        resultSet.close();
        statement.close();
*/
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