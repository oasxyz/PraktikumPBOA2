import java.io.FileInputStream;
import java.io.ObjectInputStream;


public class ReadSerializedPerson {

    public static void main(String[] args) {

        try {

            FileInputStream fileIn =
                    new FileInputStream("person.ser");

            ObjectInputStream in =
                    new ObjectInputStream(fileIn);

            Person p = (Person) in.readObject();

            in.close();
            fileIn.close();

            System.out.println("Nama : " + p.getName());

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}