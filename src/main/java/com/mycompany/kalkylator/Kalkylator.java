/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.kalkylator;

import java.util.Scanner;

/**
 *
 * @author dator
 */
public class Kalkylator {

    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);
            System.out.println("Kalkylator");
            System.out.println("Räknesätt som stödjs + - * / %");
            System.err.println("Skriv Avsluta för att stänga");
            
            String input = scan.nextLine();       
            
            if(input.equals("Avsluta")) {
                System.exit(0);
                       }

            try {
                double resultat = beräkning(input);
                System.out.printf("Resultat: %.2f%n", resultat);
                
            } catch (Exception e) {
                System.out.println("Felaktig input.");
            }
        }
    

    public static double beräkning(String uttryck) {

        String[] index = uttryck.trim().split(" ");
        
        
        double resultat = Double.parseDouble(index[0]);
        
        for (int i = 1; i < index.length; i += 2) {
            String räknesätt = index[i];
            double input = Double.parseDouble(index[i + 1]);

            switch (räknesätt) {
                case "+" -> resultat += input;
                case "-" -> resultat -= input;
                case "*" -> resultat *= input;
                case "/" -> resultat /= input; 
                case "%" -> resultat %= input; 
                default -> throw new IllegalArgumentException("Ogiltigt input");
            }
        }
        return resultat;
    }
}
