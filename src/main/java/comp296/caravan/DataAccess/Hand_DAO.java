package comp296.caravan.DataAccess;

import comp296.caravan.LogicObject.*;
import comp296.caravan.DataStructure.LinkedListSorted;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Hand_DAO implements DataAccessInterface<Hand> { //Implementation in progress.
    private String SQL;

    public Hand_DAO() {
        SQL = "";
    }
    @Override public void write(Hand hand) {
        LinkedListSorted<Card> cards = hand.getCards();
        Card card;
        try(Connection connection = DriverManager.getConnection(URL);)
        {
            SQL = "INSERT INTO hand (PK_hand, FK_game, holder) VALUES ('"+hand.getID()+"', '"+hand.getGameID()+"', '"+hand.isPlayer()+"')";
            try(Statement statement = connection.createStatement()) {
                statement.executeUpdate(SQL);
            }
            for(int nav=0; nav<cards.size(); nav++) {
                //Resume here.
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
    @Override public Hand read(Hand hand) {
        SQL = "";
        return null; 
    }
    @Override public void update(Hand hand) {
        SQL = "";
    }
    @Override public void delete(Hand hand) {
        SQL = "";
    }
}