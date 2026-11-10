package comp296.caravan.DataAccess;

import comp296.caravan.LogicObject.*;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Game_DAO implements DataAccessInterface<Game> { //Implementation in progress.
    private String SQL;

    public Game_DAO() {
        SQL = "";
    }
    @Override public void write(Game game) {
        SQL = "";
    }
    @Override public Game read(Game game) {
        SQL = "";
        return null;
    }
    @Override public void update(Game game) {
        SQL = "";
    }
    @Override public void delete(Game game) {
        SQL = "";
    }

}
