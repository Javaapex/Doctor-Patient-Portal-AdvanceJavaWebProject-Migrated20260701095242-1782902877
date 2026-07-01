package com.hms.admin.servlet;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class SpecialistTest {

    private Specialist specialist;

    @BeforeEach
    public void setUp() {
        specialist = new Specialist();
    }

    @Test
    public void testDefaultConstructor() {
        assertNotNull(specialist);
        assertEquals(0, specialist.getId());
        assertNull(specialist.getSpecialistName());
    }

    @Test
    public void testParameterizedConstructor() {
        Specialist spec = new Specialist(1, "Cardiology");
        assertEquals(1, spec.getId());
        assertEquals("Cardiology", spec.getSpecialistName());
    }

    @Test
    public void testSetIdAndGetId() {
        specialist.setId(5);
        assertEquals(5, specialist.getId());
    }

    @Test
    public void testSetSpecialistNameAndGetSpecialistName() {
        specialist.setSpecialistName("Neurology");
        assertEquals("Neurology", specialist.getSpecialistName());
    }

    @Test
    public void testSetIdWithZero() {
        specialist.setId(0);
        assertEquals(0, specialist.getId());
    }

    @Test
    public void testSetSpecialistNameWithEmptyString() {
        specialist.setSpecialistName("");
        assertEquals("", specialist.getSpecialistName());
    }

    @Test
    public void testSetSpecialistNameWithNull() {
        specialist.setSpecialistName(null);
        assertNull(specialist.getSpecialistName());
    }
}