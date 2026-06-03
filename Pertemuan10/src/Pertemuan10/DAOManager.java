public class DAOManager {

    private static PersonDAO personDAO =
            new MySQLPersonDAO();

    public static PersonDAO getPersonDAO() {
        return personDAO;
    }
}