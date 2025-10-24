package com.mycompany.mavenproject3;

import java .util.Scanner; 
public class LabTask2 {    
    public static void main(String[] args) { 
    Scanner x = new Scanner(System.in); 
    System.out.println("Bank ATM Simulator!"); 
    System.out.println("Enter Your PIN"); 
    String pin="1234"; 
    int tries=3; 
    int amount=200; 
    for(int i=1;i<=3;i++){ 
        String pin1=x.nextLine(); 
        if(pin.equals(pin1)){ 
            System.out.println("Access Granted"); 
            System.out.println("ATM Menu"); 
            System.out.println("1-Deposit"); 
            System.out.println("2-Withdraw"); 
            System.out.println("3-Check Balance"); 
            System.out.println("4-Exit"); 
            int opt=x.nextInt(); 
            switch (opt) { 
                case 1 :                      
                        System.out.println("Enter Amount "); 
                        int amt1=x.nextInt(); 
                        amount=deposit(amt1,amount); 
                        System.out.println("Balance = "+amount+"$"); 
                        System.out.println("Thanks For Using "); 
                        System.out.println("Remove Card!!"); 
                        break; 
                     
                case 2 :                      
                        System.out.println("Enter Amount To Withdraw"); 
                        int amt=x.nextInt(); 
                        amount=withdraw(amt,amount); 
                        System.out.println("Current Balance = "+amount+"$"); 
                        System.out.println("Remove Card!!"); 
                        break; 
                     
                case 3 : 
                        viewbalance(amount); 
                        break; 
                    } 
                        break; 
    } 
        else{ 
            System.out.println("Incorrect Pin"); 
            tries--; 
            System.out.println("Remaining Attempts ="+tries); 
        } 
        if(tries==0){ 
            System.out.println("Account Blocked"); 
            return; 
        }  
    }   
} 
    static int deposit(int x,int y){ 
        return x+y; 
    } 
    static int withdraw(int x,int y){ 
       if(y<x){ 
           System.out.println("Invalid Amount"); 
           System.out.println("withdraw Amount more than balance"); 
           return y; 
       } 
       else { 
           System.out.println("Thanks For Using "); 
           return y-x; 
       }    
    } 
    static void viewbalance(int x){ 
        System.out.println("Current Account Balance is "+x+"$"); 
        System.out.println("Remove Card!!"); 
    } 
} 
 