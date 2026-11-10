package comp296.caravan.DataAccess;

import comp296.caravan.LogicObject.*;
import comp296.caravan.DataStructure.LinkedListSorted;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Hand_DAO implements DataAccessInterface<Hand> {
    private String SQL;

    public Hand_DAO() {
        SQL = "";
    }
    @Override public void write(Hand hand) {
        try(Connection connection = DriverManager.getConnection(URL);)
        {
            SQL = "INSERT INTO hand (PK_hand, FK_game, holder) VALUES ('"+hand.getID()+"', '"+hand.getGameID()+"', '"+hand.isPlayer()+"')";
            try(Statement statement = connection.createStatement()) {
                statement.executeUpdate(SQL);
            }
            LinkedListSorted<Card> cards = hand.getCards();
            Card card;
            for(int nav=0; nav<cards.size(); nav++) {
                card = cards.getNext();
                SQL = "UPDATE cardReal SET (FK_hand, active) VALUES ('"+hand.getID()+"', 'true') WHERE PK_card = '"+card.getID()+"'";
                try(Statement statement = connection.createStatement()) {
                    statement.executeUpdate(SQL);
                }
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
    @Override public Hand read(Hand hand) {
        Hand result = null;
        try(Connection connection = DriverManager.getConnection(URL);)
        {
            SQL = "SELECT * FROM hand WHERE FK_game = '"+hand.getGameID()+"' AND holder = '"+hand.isPlayer()+"'";
            try(Statement statement = connection.createStatement();) {
                try(ResultSet resultSet = statement.executeQuery(SQL);) {
                    result = new Hand(resultSet.getString("PK_hand"), resultSet.getString("FK_game"), resultSet.getBoolean("holder"));
                }
            }
            Card card;
            SQL = "SELECT * FROM cardReal WHERE FK_hand = '"+hand.getID()+"'";
            try(Statement statement = connection.createStatement();) {
                try(ResultSet resultSet = statement.executeQuery(SQL);) {
                    while(resultSet.next()) {
                        card = new Card(resultSet.getString("PK_card"), resultSet.getString("FK_hand"), resultSet.getInt("FK_cardMaster"));                     
                        hand.addCard(card);
                    }
                }
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return result;
    }
    @Override public void update(Hand hand) {
        try(Connection connection = DriverManager.getConnection(URL);)
        {
            SQL = "SELECT * FROM cardReal WHERE FK_hand = '"+hand.getID()+"'";
            try(Statement statement1 = connection.createStatement();) {
                try(ResultSet resultSet = statement1.executeQuery(SQL);) {
                    while(resultSet.next()) {
                        SQL = "UPDATE cardReal SET (FK_hand, active) VALUES (NULL, 'false') WHERE PK_card = '"+resultSet.getString("PK_card")+"'";
                        try(Statement statement2 = connection.createStatement();) {
                            statement2.executeUpdate(SQL);
                        }
                    }
                }
            }
            LinkedListSorted<Card> cards = hand.getCards();
            Card card;
            for(int nav=0; nav<cards.size(); nav++) {
                card = cards.getNext();
                SQL = "UPDATE cardReal SET (FK_hand, active) VALUES ('"+hand.getID()+"', 'true') WHERE PK_card = '"+card.getID()+"'";
                try(Statement statement = connection.createStatement();) {
                    statement.executeUpdate(SQL);
                }
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
    @Override public void delete(Hand hand) {
        try(Connection connection = DriverManager.getConnection(URL);)
        {
            SQL = "DELETE FROM hand WHERE PK_hand = '"+hand.getID()+"'";
            try(Statement statement = connection.createStatement();) {
                statement.executeUpdate(SQL);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
}