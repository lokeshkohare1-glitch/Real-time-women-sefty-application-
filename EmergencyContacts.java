
package com.example.womensafetyalert;

import java.util.ArrayList;
import java.util.List;

public class EmergencyContacts {

    private List<String> contacts;

    public EmergencyContacts() {
        contacts = new ArrayList<>();
    }

    public void addContact(String name, String phone) {
        contacts.add(name + " - " + phone);
    }

    public List<String> getContacts() {
        return contacts;
    }

    public void displayContacts() {
        for (String contact : contacts) {
            System.out.println(contact);
        }
    }
}
