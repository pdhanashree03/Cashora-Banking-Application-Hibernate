package com.service;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.config.HibernateUtil;
import com.model.*;

public class Bank {

	Scanner s=new Scanner(System.in);
	
	public void createAccount() {
		
		SessionFactory sf=HibernateUtil.getSessionFactory();
		Session session=sf.openSession();
		Transaction tx=session.beginTransaction();
		
		Account acc=new Account();
		
		System.out.println("Enter Account No: ");
		acc.setAccNo(s.nextInt());
		System.out.println("Enter Account Holder Name: ");
		acc.setPersonName(s.next()+s.nextLine());
		System.out.println("Enter Contact: ");
		acc.setContact(s.nextLong());
		System.out.println("Enter Age: ");
		int age=s.nextInt();

			if(age>=18) {			
				acc.setAge(age);
				System.out.println(" ");
			}else {
				System.out.println("Should be above 18");
				System.out.println(" ");
				return;
			}
		
		System.out.println("Enter balance: ");
		acc.setBalance(s.nextDouble());
		System.out.println("Account created successfully......");
		System.out.println(" ");
		
		session.persist(acc);
		tx.commit();
		session.close();
	}
	
	public void depositeMoney() {
		
		SessionFactory sf=HibernateUtil.getSessionFactory();
		Session session = sf.openSession();
		Transaction tx=session.beginTransaction();
		
		System.out.println("Enter account number: ");
		int aNo=s.nextInt();
		
		Account acc=session.get(Account.class, aNo);
		if(acc!=null) {
			System.out.println("Enter amount to deposite: ");
			double amt=s.nextDouble();
			if(amt<=0) {
				System.out.println("Invalid amount");
			}else {
				acc.setBalance(acc.getBalance()+amt);
			}
			
			System.out.println(" ");
			System.out.println("Amount deposited suessfully....");
			System.out.println(" ");
			session.update(acc);
			tx.commit();
			
		}else {
			System.out.println("Account "+ aNo + " not found");
			System.out.println(" ");
		}
		session.close();
	}
	
	public void withdrawMoney() {
		SessionFactory sf=HibernateUtil.getSessionFactory();
		Session session=sf.openSession();
		Transaction tx=session.beginTransaction();
		
		System.out.println("Enter account number: ");
		int aNo=s.nextInt();
		
		Account acc=session.get(Account.class, aNo);
		if(acc!=null) {
			System.out.println("Enter amount to withdraw: ");
			double amt=s.nextDouble();
			if(acc.getBalance()>=amt) {
				acc.setBalance(acc.getBalance()-amt);
				System.out.println(" ");
				session.update(acc);
				tx.commit();
			}else {
				System.out.println("Insufficient bank balance");
				System.out.println(" ");
			}
		}else {
			System.out.println("Account "+ aNo + " not found");
			System.out.println(" ");
		}
		session.close();
	}
	
	public void display() {
		SessionFactory sf=HibernateUtil.getSessionFactory();
		Session session=sf.openSession();
		
		System.out.println("Enter Account Number: ");
		int aNo=s.nextInt();
		
		Account acc=session.get(Account.class, aNo);
		if(acc!=null) {
			System.out.println("Details of Account"+aNo);
			System.out.println(" ");
			System.out.println("Account Number: "+acc.getAccNo());
			System.out.println("Account Holder Name: "+acc.getPersonName());
			System.out.println("Age: "+acc.getAge());
			System.out.println("Contact Number: "+acc.getContact());
			System.out.println("Balance: "+acc.getBalance());
			System.out.println(" ");
		}else {
			System.out.println("Account " + aNo + " not found");
			System.out.println(" ");
		}
		session.close();
	}
	
	public void checkBalance() {
		SessionFactory sf=HibernateUtil.getSessionFactory();
		Session session=sf.openSession();
		
		System.out.println("Enter Account Number: ");
		int aNo=s.nextInt();
		
		Account acc=session.get(Account.class, aNo);
		if(acc!=null) {
			System.out.println("Current Balance of Account "+aNo+" is "+acc.getBalance());
			System.out.println(" ");
		}else {
			System.out.println("Account " + aNo + " not found");
			System.out.println(" ");
		}
		 session.close();
	}
}
