/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.pr4_komagorovis;

/**
 *
 * @author Komagorov
 */
class MyThread extends Thread {

    @Override
    public void run() {
        // Код для выполнения в отдельном потоке
        System.out.println("Поток " + getName() + " начал выполнение.");
    }
}

class MyThread2 extends Thread {

    @Override
    public void run() {
        // Код для выполнения в отдельном потоке
        System.out.println("Поток " + getName() + " начал выполнение.");
    }
}

class MyThread3 extends Thread {

    @Override
    public void run() {
        // Код для выполнения в отдельном потоке
        System.out.println("Поток " + getName() + " начал выполнение.");
    }
}

/**
 *
 * @author Komagorov
 */
public class App {
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Создание нового потока
        MyThread myThread = new MyThread();
        // Запуск нового потока
        myThread.start();

        System.out.println("Основной поток продолжает выполнение.");
        
        MyThread2 myThread2 = new MyThread2();
        // Запуск нового потока
        myThread2.start();

        System.out.println("Основной поток продолжает выполнение.");
        
        MyThread3 myThread3 = new MyThread3();
        // Запуск нового потока
        myThread3.start();

        System.out.println("Основной поток продолжает выполнение.");
    }
}

