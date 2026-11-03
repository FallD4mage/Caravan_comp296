package comp296.caravan.DataAccess;

public interface DataAccessInterface<T> {
    public static final String URL = "jdbc:sqlite:caravan.db";

    public void write(T data);
    //Creates a new database entry in table T (or other associated tables) with the information provided in the parameter data.

    public T read(T data);
    //Returns an object of type T, populated with values read from the database based on identifiers of parameter data (such as foreign keys).
    //Returns null if no valid entry exists.

    public void update(T data);
    //Updates the database entry with the same ID as the parameter data in the database, to reflect the changes in the parameter data.

    public void delete(T data);
    //Deletes the database entry of the parameter data from the database.
}