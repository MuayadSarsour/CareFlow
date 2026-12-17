
package com.careflow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CiCdDemoTest {

    @Test
    void demoTest() {
        assertEquals(5, 2 + 2,
                "Intentional failure for CI/CD demonstration");
    }
}
