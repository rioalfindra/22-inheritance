package com.tutorial;

//BaseClass or Parent Class or Super class
public class Hero{

    String name;
    double powerAttack, health;

    //Constructor
    Hero(String inputName, double inputPowerAttack, double inputHealth){
      this.name = inputName;
      this.powerAttack = inputPowerAttack;
      this.health = inputHealth;
    }

    //Method Attacking
    void Attacking(Hero opponant){
      System.out.println("\n" + this.name + " Attacking " + opponant.name + " with damage " + powerAttack);
      opponant.gotDamage(this.powerAttack);
    }

    //Method gotDamage -> Override
    void gotDamage(double powerAttack){
      System.out.println(this.name + " Receive damage " + powerAttack + "\n");
      this.health -= powerAttack;
    }



    //Method Show -> Override
    void display(){
        System.out.println("Name Hero : " + this.name);
        System.out.println("Power Attack : " + this.powerAttack);
        System.out.println("Health : " + this.health);
        System.out.println("========================");
    }


}
