package org.example;

import org.example.mobile.Contact;
import org.example.mobile.MobilePhone;
import org.example.models.Grocery;

public class Main {
    public static void main(String[] args) {
        MobilePhone phone = new MobilePhone("5550001122");
        phone.addNewContact(Contact.createContact("Bob", "31415926"));
        phone.addNewContact(Contact.createContact("Alice", "16180339"));
        phone.printContact();

        Grocery.startGrocery();
    }
}
