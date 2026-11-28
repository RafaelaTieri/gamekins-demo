package br.edu.tcc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MutationE2ETargetTest {

    @Test
    void shouldReturnPositiveResult() {
        assertEquals(4, MutationE2ETarget.increment(3));
    }
}
