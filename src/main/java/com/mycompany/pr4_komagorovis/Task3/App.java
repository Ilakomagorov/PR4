/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.pr4_komagorovis.Task3;

import java.util.Scanner;

/**
 *
 * @author Komagorov
 */
public class App {

    public static void main(String[] args) {
        
        
        Scanner scunner = new Scanner(System.in);
        // Ввод чисел через консоль
        System.out.print("Input a number: ");
        int num = scunner.nextInt();
        System.out.print("Input a number: ");
        int num2 = scunner.nextInt();
        System.out.print("Input a number: ");
        int num3 = scunner.nextInt();
        
        
        
        Thread thread1 = new Thread(() -> {
            System.out.println("Thread 1 is running");
            
            try {
                
                Thread.sleep(num); // Имитация работы

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Thread 1 has finished");
        });

        Thread thread2 = new Thread(() -> {
            System.out.println("Thread 2 is running");
            
            try {
                Thread.sleep(num2); // Имитация работы

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Thread 2 has finished");
        });
        
        Thread thread3 = new Thread(() -> {
            System.out.println("Thread 3 is running");
            
            try {
                
                Thread.sleep(num3); // Имитация работы

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Thread 3 has finished");
        });

        thread1.start();
        thread2.start();
        thread3.start();
        
        
        try {
            
            thread1.join(); // Ожидаем завершения thread1
            thread2.join(); // Ожидаем завершения thread2
            thread3.join(); // Ожидаем завершения thread2
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Both threads have finished. Main thread resumes.");
    }
}