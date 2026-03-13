package com.comarch.szkolenia.obiektowosc;


import com.comarch.szkolenia.obiektowosc.pakiet.Pies;

import java.util.Random;

public class App {
    static void main() {
        Client client = new Client();

        Client client2 = new Client();

        client.name = "Janusz";

        int x = 5;
        client.age = 30;

        client.pesel = 123;

        int a = 5;
        int b = 5;

        System.out.println(a == b);

        Client c1 = new Client();
        c1.name = "Janusz";
        c1.surname = "Kowalski";
        c1.age = 30;
        c1.pesel = 123;

        Client c2 = c1;

        c1.name = "Zbyszek";

        System.out.println(c1.name);
        System.out.println(c2.name);

        Client c3 = new Client();
        System.out.println(c3.name);
        System.out.println(c3.surname);
        System.out.println(c3.age);
        System.out.println(c3.pesel);

        //c3.name.getBytes();

        c3.name = "Zbyszek";



        c3.name = null;

        String[] tab = new String[10];

        System.out.println(tab[0]);

        String s;


        Client c4 = new Client();
        c4.name = "Karol";
        int wynik = c4.add(4,8);
        System.out.println(wynik);
        c4.powiedzImie();

        Client c5 = new Client();
        c5.name = "Mateusz";
        c5.powiedzImie();


        Client c6 = new Client(
                null,
                "Jakis",
                50,
                1234);

        System.out.println(c6.name);
        System.out.println(c6.surname);
        System.out.println(c6.age);
        System.out.println(c6.pesel);

        c6.add(3,5);
        c6.add(3.3, 4.4);

        System.out.println("abc");
        System.out.println(5);
        System.out.println(5.5);

        Pies pies = new Pies();
        com.comarch.szkolenia.obiektowosc.pakiet.Pies pies2 =
                new com.comarch.szkolenia.obiektowosc.pakiet.Pies();

        Random random = new Random();
    }
}
