/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pertemuan12;
import java.util.*;
/**
 *
 * @author ACER
 */
public class DiskonLambda {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Halo Dunia");
        
        // tanpa lambda
        IDiskon diskonMerdeka = new IDiskon(){
            public double hitungDiskon(int harga){
                return harga - (harga * 0.3);
            }
        };
        
        // dengan lambda
        IDiskon diskonLebaran = (harga) -> harga - (harga * 0.4);
        
        // dengan lambda blok statement
        IDiskon diskonBiasa = (harga) -> {
            return harga - (harga * 0.1);
        };
        System.out.println("=== TEST LAMBDA 1 ===");
        System.out.println("Diskon Merdeka: " + diskonMerdeka.hitungDiskon(45000));
        System.out.println("Diskon Lebaran: " + diskonLebaran.hitungDiskon(45000));
        System.out.println("Diskon Biasa: " + diskonBiasa.hitungDiskon(45000));
    }    
}
