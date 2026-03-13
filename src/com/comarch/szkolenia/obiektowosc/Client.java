package com.comarch.szkolenia.obiektowosc;

public class Client {
    String name;
    String surname;
    int age;
    long pesel;

    Client(String name, String surname, int age, long pesel) {
        this(name, surname);
        this.age = age;
        this.pesel = pesel;
    }

    Client(String name, String surname) {
        this();
        this.name = name;
        this.surname = surname;
    }

    Client() {

    }

    int add(int x, int y) {
        return x + y;
    }

    double add(double x, double y) {
        return x + y;
    }

    void powiedzImie() {
        System.out.println(this.name);
    }

    String getImie() {
        return this.name;
    }
}
