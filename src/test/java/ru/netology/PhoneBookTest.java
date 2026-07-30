package ru.netology;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PhoneBookTest {
    @Test
    public void testAdd() {
        PhoneBook phoneBook = new PhoneBook();
        assertEquals(1, phoneBook.add("Alice", "111"));
        assertEquals(2, phoneBook.add("Bob", "222"));
    }

    @Test
    public void testFindByNumber() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Alice", "111");
        assertEquals("Alice", phoneBook.findByNumber("111"));
        assertEquals(null, phoneBook.findByNumber("999"));
    }

    @Test
    public void testFindByName() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Alice", "111");
        assertEquals("111", phoneBook.findByName("Alice"));
        assertEquals(null, phoneBook.findByName("Unknown"));
    }

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @Test
    public void testPrintAllNames() {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Charlie", "333");
        phoneBook.add("Alice", "111");
        phoneBook.add("Bob", "222");

        phoneBook.printAllNames();

        String expectedOutput = "Alice\nBob\nCharlie\n";
        assertEquals(expectedOutput, outContent.toString());
    }

}
