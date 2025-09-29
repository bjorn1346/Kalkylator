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
            
        }
    }



