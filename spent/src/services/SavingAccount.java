/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;

import bankSystem.BankSystem;
import exceptions.InsufficientDeposit;

/**
 *
 * @author Lab Informatika
 */
public class SavingAccount extends Account implements BankSystem{
    private int saldo;

    public int getSaldo() {
        return saldo;
    }

    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }

    public void tampilkanPemilik(String nama) {
        String namaPemilik = nama;
        System.out.println("Pemilik Rekening Tabungan: " + namaPemilik);
    }


    @Override
    public void transfer(int nominal) {
             try {
            if (nominal < 50000) {
                throw new InsufficientDeposit("Nominal tidak boleh minus");
            }

            int saldoAwal = getSaldo();
            int saldoAkhir = saldoAwal - nominal;

            if (saldoAkhir < 50000) {
                throw new InsufficientDeposit("Saldo tidak cukup");
            }

            setSaldo(saldoAkhir);

            System.out.println("Saldo awal : " + saldoAwal);
            System.out.println("Tarik tunai : " + nominal);
            System.out.println("Saldo akhir : " + getSaldo());

        } catch (InsufficientDeposit e) {
            System.out.println(e.getMessage());
        }
    }
}


