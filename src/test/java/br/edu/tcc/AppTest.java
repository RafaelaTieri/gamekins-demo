package br.edu.tcc;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

public class AppTest {

    @Test
    void shouldPrintHelloWorld() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try (PrintStream testOut = new PrintStream(
                output, true, StandardCharsets.UTF_8)) {
            System.setOut(testOut);
            App.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }

        assertEquals(
                "Hello World!" + System.lineSeparator(),
                output.toString(StandardCharsets.UTF_8)
        );
    }

    @Test
    void shouldAddTwoNumbers() {
        assertEquals(5, App.add(2, 3));
        assertEquals(-1, App.add(2, -3));
    }

    @Test
    public void shouldCoverAppConstructor(){
        new App();
    }
}
