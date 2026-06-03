import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;


public class SerializePerson {

    public static void main(String[] args) {

        Person p = new Person("Jeki");

        try {
            FileOutputStream fileOut =
                    new FileOutputStream("person.ser");

            ObjectOutputStream out =
                    new ObjectOutputStream(fileOut);

            out.writeObject(p);

            out.close();
            fileOut.close();

            System.out.println("Object berhasil disimpan");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}