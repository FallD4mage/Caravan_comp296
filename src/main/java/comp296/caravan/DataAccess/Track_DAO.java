package comp296.caravan.DataAccess;

import comp296.caravan.LogicObject.*;
import comp296.caravan.DataStructure.LinkedList;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Track_DAO implements DataAccessInterface<Track> { //Implementation in progress.
    private String SQL;

    public Track_DAO() {
        SQL = "";
    }
    @Override public void write(Track track) {
        SQL = "";
    }
    @Override public Track read(Track track) {
        SQL = "";
        return null;
    }
    @Override public void update(Track track) {
        SQL = "";
    }

    @Override public void delete(Track track) {
        SQL = "";
    }
}