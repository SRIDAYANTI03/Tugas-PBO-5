/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Sri Dayanti
 */
import java.util.Scanner;

public class IMT {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double berat, tinggi, imt;
        String kriteria;

        System.out.print("Berat Badan (kg): ");
        berat = input.nextDouble();

        System.out.print("Tinggi Badan (m): ");
        tinggi = input.nextDouble();

        imt = berat / (tinggi * tinggi);

        if (imt < 18.5) {
            kriteria = "Berat Badan Kurang";
        } else if (imt <= 24.9) {
            kriteria = "Berat Badan Ideal";
        } else if (imt <= 29.9) {
            kriteria = "Berat Badan Lebih";
        } else if (imt <= 39.9) {
            kriteria = "Gemuk";
        } else {
            kriteria = "Sangat Gemuk";
        }

        System.out.println("\n=== OUTPUT ===");
        System.out.println("Nilai IMT: " + imt);
        System.out.println("Kriteria: " + kriteria);
    }
}
    

