package com.tutorial;

//Subclass Hero or Child Class from Hero
public class HeroStrength extends Hero {
    String type = "Strength";
    double powerStrength;

    //Constructor dari Superclass
    HeroStrength(String name, double powerAttack, double health){
        super(name, powerAttack, health);
        this.powerStrength = 20;
    }

    @Override
    void display(){
        super.display();
        System.out.println("Type Hero : " + this.type);
        System.out.println("Power Strength : " + this.powerStrength);
    }

    @Override
    void gotDamage(double damage){
        System.out.println(this.name + " Receive half damage " + damage + "\n");
        this.health -=  0.5 * damage;
    }
}
