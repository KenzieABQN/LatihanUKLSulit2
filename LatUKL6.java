/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.latukl6;

/**
 *
 * @author Kenji
 *
 */

import java.util.Scanner;
public class LatUKL6 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int baris = 2;
        int kolom = 2;
        
        int[][] matriksa = new int[baris][kolom];
        int[][] matriksb = new int[baris][kolom];
        int[][] hasil = new int[baris][kolom];
        
        for (int i = 0; i < baris; i++)
        {
            for (int j = 0; j < kolom; j++)
            {
                System.out.print("A [" + i + "][" + j + "]: ");
                matriksa[i][j] = input.nextInt();
            }
        }
        
        for (int i = 0; i < baris; i++)
        {
            for (int j = 0; j < kolom; j++)
            {
                System.out.print("B [" + i + "][" + j + "]: ");
                matriksb[i][j] = input.nextInt();
            }
        }
        
        for (int i = 0; i < baris; i++)
        {
            for (int j = 0; j < kolom; j++)
            {
                hasil[i][j] = matriksa[i][j] + matriksb[i][j];
            }
        }
        
        System.out.println("Hasil penjumlahan matriks a + b =");
        for (int i = 0; i < baris; i++)
        {
            for (int j = 0; j < kolom; j++)
            {
                System.out.print(hasil[i][j] + " ");
            }
            System.out.println();
        }
        
        
    }
}
