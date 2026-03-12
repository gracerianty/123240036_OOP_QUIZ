/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;

import exceptions.InsufficientDeposit;

/**
 *
 * @author Lab Informatika
 */
public class InvestmentAccount extends Account{
        private int saldo;

    public int getSaldo() {
        return saldo;
    }

    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }

    public InvestmentAccount(String name, String nik, String age) {
        super(name, nik, age);
    }
 public void investment(int nominal) {
           try {
            if (nominal < 0) {
                throw new InsufficientDeposit("Nominal tidak boleh minus");
            }

            int saldoAwal = getSaldo();
            int saldoAkhir = saldoAwal + nominal;

            setSaldo(saldoAkhir);

            System.out.println("Saldo awal : " + saldoAwal);
            System.out.println("Setor tunai : " + nominal);
            System.out.println("Saldo akhir : " + getSaldo());

        } catch (InsufficientDeposit e) {
            System.out.println(e.getMessage());
        }
}

}
