package com.tutorial;

public class Main {
    public static void main(String[] args) {
      
        //Menggunakan Constructor di Superclass
        Hero hanabi = new Hero("Hanabi", 10, 100);

        //Menggunakan Constructor di Subclass
        HeroStrength Yuzong = new HeroStrength("Yu Zong", 20, 100);

        //Checking hero
        hanabi.display();
        Yuzong.display();
        
        //Check method Attack
        hanabi.Attacking(Yuzong);

        //checking Hero
        hanabi.display();
        Yuzong.display();
        
        //Check method Attack
        Yuzong.Attacking(hanabi);
        hanabi.display();
        Yuzong.display();

    }   
}
