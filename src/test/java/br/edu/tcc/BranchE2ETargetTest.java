package br.edu.tcc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class BranchE2ETargetTest {

    @Test
    void shouldClassifyPositiveNumber() {
        assertEquals("positive", BranchE2ETarget.classify(1));
    }

    @Test
    void shouldClassifyNegativeNumber() {
        assertEquals("non-positive", BranchE2ETarget.classify(-1));
    }

    @Test
    void shouldClassifyZeroAsNonPositive() {
        assertEquals("non-positive", BranchE2ETarget.classify(0));
    }
}