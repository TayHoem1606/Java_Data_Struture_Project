/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import entity.Donee;
import adt.SortedDoublyLinkedList;
import adt.SortedListInterface;

/**
 *
 * @author Tay Tem Hoe
 */
public class DoneeInitializer {
    public static SortedListInterface<Donee> initializeDonees(){
        // Adding Donee objects and return  donee Obejcts
        SortedListInterface<Donee> donees = new SortedDoublyLinkedList<>();
        donees.add(new Donee("DE001", "Alice Johnson", "011-68999828", "456 Oak St", "54321", 'I')); // Individu
        donees.add(new Donee("DE002", "Hope Orphanage", "03-88822233", "789 Pine St", "45678", 'O')); // Organization - Orphanage
        donees.add(new Donee("DE003", "Tzu Chi Home", "03-98876654", "123 Elm St", "12345", 'O')); // Organization - Tzu Chi Home
        donees.add(new Donee("DE004", "Nora Family", "017-9987766", "22 Maple Rd", "23456", 'F')); // Family
        donees.add(new Donee("DE005", "Greenwood Nursing Home", "03-99322121", "101 Birch Ave", "34567", 'O')); // Organization - Nursing Home
        donees.add(new Donee("DE006", "Samuel Tan", "019-6677889", "202 Oakridge Blvd", "45689", 'I')); // Individu
        donees.add(new Donee("DE007", "Starlight Charity", "03-98765432", "10 Sunset Blvd", "56789", 'O')); // Organization - Others
        donees.add(new Donee("DE008", "Wong Family", "016-9988776", "33 Hillcrest Dr", "67890", 'F')); // Family
        donees.add(new Donee("DE009", "Emily Rose", "012-3456789", "200 Spruce Ln", "78901", 'I')); // Individu
        donees.add(new Donee("DE010", "Sunshine Orphanage", "03-88997766", "78 Cedar St", "89012", 'O')); // Organization - Orphanage
        return donees;
    }
}
