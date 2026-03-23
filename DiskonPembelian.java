/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Sri Dayanti
 */
import java.util.Scanner;

public class DiskonPembelian {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double totalPembelian, potongan, jumlahBayar;

        System.out.print("Total Pembelian: ");
        totalPembelian = input.nextDouble();

        if (totalPembelian < 50000) {
            potongan = 0.05 * totalPembelian;
        } else {
            potongan = 0.20 * totalPembelian;
        }

        jumlahBayar = totalPembelian - potongan;

        System.out.println("\n=== OUTPUT ===");
        System.out.println("Total Pembelian: " + totalPembelian);
        System.out.println("Besarnya Potongan: " + potongan);
        System.out.println("Jumlah yang Harus Dibayar: " + jumlahBayar);
    }
}