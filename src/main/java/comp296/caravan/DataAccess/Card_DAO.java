package comp296.caravan.DataAccess;

import comp296.caravan.LogicObject.*;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Card_DAO implements DataAccessInterface<Card> {
    private String SQL;

    public Card_DAO() {
        SQL = "";
    }
    @Override public void write(Card card) {
        SQL = "";
    }
    @Override public Card read(Card card) {
        return null; 
        //This does effectively nothing (for now) because cards should not be read from the database on an individual level (until I realize I should).
    }
    public Card readMaster(Card card) {
        SQL = "SELECT * FROM cardMaster WHERE PK_card ="+card.getMasterID()+";";
        Card result = null;
        try(Connection connection = DriverManager.getConnection(URL);) 
        {
            try(Statement statement = connection.createStatement();) {
                try(ResultSet resultSet = statement.executeQuery(SQL);) {
                    result = new Card(card.getID(),card.getDeckID(), resultSet.getInt("PK_card"));
                    result.setName(resultSet.getString("name"));
                    result.setImage(resultSet.getString("image"));
                    result.setValue(resultSet.getInt("value"));
                    result.setSuit(resultSet.getInt("suit"));
                }
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return result;
    }
    @Override public void update(Card card) {
        SQL = "";
    }
    @Override public void delete(Card card) {
        SQL = "";
    }
}