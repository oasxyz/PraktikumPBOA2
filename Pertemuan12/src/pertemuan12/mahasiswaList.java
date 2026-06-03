package pertemuan12;
import java.util.*;


public class mahasiswaList {
  public static void main(String[] args){
    // Membuat Map dengan String key berupa NIM dan String value berupa Nama
    Map<String, String> listMahasiswaA = new HashMap<>();
    Map<String, String> listMahasiswaB = new HashMap<>();


    // Menambahkan element
    listMahasiswaA.put("24060124120046", "Romualdus Yoas Wicaksono");
    listMahasiswaA.put("24060124120069", "Shalom Kurniawan Saputra");

    listMahasiswaB.put("2406012412179", "Probawa Sabiantu");

    System.out.println("=== LIST A ===");
    for (Map.Entry<String, String> entry : listMahasiswaA.entrySet()){
      System.out.println(entry.getKey() + " : " + entry.getValue());
    }

    System.out.println();

    System.out.println("=== LIST B ===");
    listMahasiswaB.forEach((k,v) -> System.out.println(k + " : " + v));
  }  
}
