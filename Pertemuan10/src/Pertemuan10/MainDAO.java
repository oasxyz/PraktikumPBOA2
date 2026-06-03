public class MainDAO {

    public static void main(String[] args) {

        Person p = new Person("Yoas");

        PersonDAO dao = DAOManager.getPersonDAO();

        dao.savePerson(p);
    }
}