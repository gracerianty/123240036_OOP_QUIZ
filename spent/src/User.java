
import exceptions.Underage;
import services.Account;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lab Informatika
 */
public abstract class User extends Account{
    
    public User(String name, String nik, String age) {
       
    }
    public void tampilkanUser(){
        System.out.println("User");
        System.out.println("Name: " + getname());
        System.out.println("Nik: " + getnik());
    }
    public void hitungAge() throws Underage{
        if (getage()< 17){
            throw new Underage("Umur Anda belum cukup");
        }
        System.out.println("Build Account");
    }
    
}
