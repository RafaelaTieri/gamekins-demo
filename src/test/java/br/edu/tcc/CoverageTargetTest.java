package br.edu.tcc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class CoverageTargetTest {

    @Test
    void shouldClassifyPositiveNumber() {
        assertEquals("positive", CoverageTarget.classify(1));
    }

    @Test
    void shouldClassifyNegativeNumber() {
        assertEquals("negative", CoverageTarget.classify(-1));
    }

    @Test
    void shouldClassifyZero() {
        assertEquals("zero", CoverageTarget.classify(0));
    }

    @Test
    void shouldInstantiateCoverageTarget() {
        CoverageTarget target = new CoverageTarget();
        assertNotNull(target);
    }
}