package services;

import exceptions.Underage;
import exceptions.InsufficientDeposit;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lab Informatika
 */
public abstract class Account {
    private String name;
    private String nik;
    private int age;
    

public Account(String name, String nik, String age){
  this.name = name;
  this.nik = nik;
  this.age = 0;
}

public String getname(){
    return name();
}

public String getnik(){
    return nik();
}

public int getage(){
    return age();
}
public void hitungBiaya() throws InsufficientDeposit(){
   
};

public void hitungAge() throws Underage(){
    int age = 17;
    int total = age;
    
    if(getage() < 17){
        throw new Underage("Umur Anda Belum Cukup");
    }System.err.println("Umur anda Sudah Cukup");
   
}
}
