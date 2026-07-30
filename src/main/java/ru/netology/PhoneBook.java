package ru.netology;

import java.util.HashMap;
import java.util.TreeMap;

public class PhoneBook {
    private TreeMap<String, String> nameToNumber = new TreeMap<>();
    private HashMap<String, String> numberToName = new HashMap<>();

    public int add(String name, String number) {
        nameToNumber.put(name, number);
        numberToName.put(number, name);
        return nameToNumber.size();
    }

    public String findByNumber(String number) {
        return numberToName.get(number);
    }

    public String findByName(String name) {
        return nameToNumber.get(name);
    }

    public void printAllNames() {
        for (String name : nameToNumber.keySet()) {
            System.out.println(name);
        }
    }
}
