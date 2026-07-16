package com.client;

import java.util.Scanner;

import com.service.Bank;

public class Test {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		Bank b=new Bank();
		
		while(true) {
			System.out.println("Welcome To The Bank");
			System.out.println(" ");
			System.out.println("Enter a choise: ");
			System.out.println(" ");
			System.out.println("1. Create Account");
			System.out.println("2. Deposite Money");
			System.out.println("3. Withdraw Money");
			System.out.println("4. View Details");
			System.out.println("5. Check Balance");
			System.out.println("6. Exit");
			
			int ch=s.nextInt();
			
			switch(ch) {
			
			case 1: 
				b.createAccount();
				break;
			case 2:
                b.depositeMoney();
                break;
			case 3:
				b.withdrawMoney();
				break;
			case 4:
				b.display();
				break;
			case 5:
				b.checkBalance();
				break;
			case 6:
				System.out.println("Thank you for banking with us!");
		        System.exit(0); 
            default: 
                System.out.println("Invalid");
			}
		}
		
	}
}
