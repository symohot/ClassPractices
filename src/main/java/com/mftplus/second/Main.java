package com.mftplus.second;

import com.mftplus.second.model.entity.Account;
import com.mftplus.second.model.entity.Person;
import com.mftplus.second.model.service.AccountService;
import com.mftplus.second.model.service.PersonService;

import java.util.Scanner;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PersonService pService = new PersonService();
        AccountService aService = new AccountService();
        System.out.println("Enter Person Table Values: ");
        for (int i=0;i<2;i++){
            System.out.println("Enter NationalCode: ");
            String id = scanner.next();
            System.out.println("Enter FirstName: ");
            String firstName = scanner.next();
            System.out.println("Enter LastName: ");
            String lastName = scanner.next();
            System.out.println("Enter Address: ");
            String address = scanner.next();
            Person person =new Person(id, firstName, lastName, address);
            pService.register(person);
        }
        System.out.println("Delete a row in Person table by NationalCode: ");
        System.out.println("Enter NationalCode: ");
        String id = scanner.next();
        pService.update(id);

        System.out.println("Find a row in Person table by NationalCode: ");
        System.out.println("Enter NationalCode: ");
        id = scanner.next();
        System.out.println(pService.get(id).toString());
        System.out.println();
        System.out.println("Enter Account Table Values: ");
        for (int i=0;i<2;i++){
            System.out.println("Enter id: ");
            id = scanner.next();
            UUID uuid = UUID.fromString(id);
            System.out.println("Enter Balance: ");
            long balance = scanner.nextLong();
            Account account = new Account(uuid, balance);
            aService.register(account);
        }
        System.out.println("Delete a row in Account table by ID: ");
        System.out.println("Enter ID: ");
        id = scanner.next();
        aService.update(UUID.fromString(id));

        System.out.println("Find a row in Account table by ID: ");
        System.out.println("Enter ID: ");
        id = scanner.next();
        System.out.println(aService.get(UUID.fromString(id)).toString());
    }

}
