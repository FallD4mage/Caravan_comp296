package comp296.caravan.DataAccess;

import comp296.caravan.LogicObject.*;
import comp296.caravan.DataStructure.SortedLinkedList;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Save_DAO implements DataAccessInterface<Save> {
    private String SQL;
    private Deck_DAO deckAccess;
    private Game_DAO gameAccess;

    public Save_DAO() {
        SQL = "";
        deckAccess = new Deck_DAO();
        gameAccess = new Game_DAO();
    }
    @Override public void write(Save save) {
        try(Connection connection = DriverManager.getConnection(URL);)
        {
            String date = save.getDateCreated().toString();
            SQL = "INSERT INTO save (PK_save, name, dateCreated) VALUES ('"+save.getID()+"', '"+save.getName()+"', '"+date+"');";
            try(Statement statement = connection.createStatement();) {
                statement.executeUpdate(SQL);
                deckAccess.write(save.getPlayerDeck()); //Deck Write!

                //Write Active Game.

                //Write Game Records.
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
    @Override public Save read(Save save) {
        Save result = null;
        try(Connection connection = DriverManager.getConnection(URL);)
        {
            //Implementation in progress!
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return result;
    }
    public SortedLinkedList<Save> readAll() {
        SortedLinkedList<Save> result = new SortedLinkedList<Save>();
        try(Connection connection = DriverManager.getConnection(URL);)
        {
            SQL = "SELECT * FROM save";
            try(Statement statement = connection.createStatement();) {
                try(ResultSet resultSet = statement.executeQuery(SQL);) {
                    while(resultSet.next()) {
                        LocalDateTime date = LocalDateTime.parse(resultSet.getString("dateCreated"));
                        Save save = new Save(resultSet.getString("PK_save"), resultSet.getString("name"), date, resultSet.getInt("gameCount"));

                        //Read each save to populate remaining variables.

                        result.add(save);
                    }
                }
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return result;
    }
    @Override public void update(Save save) {
        //Implementation in progress!
    }
    @Override public void delete(Save save) {
        try(Connection connection = DriverManager.getConnection(URL);)
        {
            SQL = "DELETE FROM save WHERE PK_save = '"+save.getID()+"';";
            try(Statement statement = connection.createStatement();) {
                //deckAccess.delete(save.getDeck());
                statement.executeUpdate(SQL);
                //Delete other data associated with save.
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
}
