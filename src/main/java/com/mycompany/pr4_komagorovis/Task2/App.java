/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.pr4_komagorovis.Task2;

/**
 *
 * @author Komagorov
 */

public class App {

    /**
     * @param args the command line arguments
     * @throws java.lang.InterruptedException
     */
    public static void main(String[] args) throws InterruptedException {
        class MyRunnable1 implements Runnable {

            @Override
            public void run() {
                // Код для выполнения в этом потоке
            }
        }
        
        class MyRunnable2 implements Runnable {

            @Override
            public void run() {
                // Код для выполнения в этом потоке
            }
        }
        
        class MyRunnable3 implements Runnable {

            @Override
            public void run() {
                // Код для выполнения в этом потоке
            }
        }

        // Создание и запуск нового потока
        Thread thread1 = new Thread(new MyRunnable1());
        thread1.start();
        
        // Создание и запуск нового потока
        Thread thread2 = new Thread(new MyRunnable2());
        thread2.start();
        
        // Создание и запуск нового потока
        Thread thread3 = new Thread(new MyRunnable3());
        thread3.start();
    }
}
    
     