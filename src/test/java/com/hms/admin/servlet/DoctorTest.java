package com.hms.admin.servlet;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DoctorTest {

    @Test
    public void testDefaultConstructorCreatesEmptyDoctor() {
        Doctor doctor = new Doctor();
        assertEquals(0, doctor.getId());
        assertNull(doctor.getFullName());
        assertNull(doctor.getDateOfBirth());
        assertNull(doctor.getQualification());
        assertNull(doctor.getSpecialist());
        assertNull(doctor.getEmail());
        assertNull(doctor.getPhone());
        assertNull(doctor.getPassword());
    }

    @Test
    public void testParameterizedConstructorInitializesFields() {
        Doctor doctor = new Doctor("John Doe", "1980-01-01", "MD", "Cardiology", "john@example.com", "1234567890", "pass123");
        assertEquals("John Doe", doctor.getFullName());
        assertEquals("1980-01-01", doctor.getDateOfBirth());
        assertEquals("MD", doctor.getQualification());
        assertEquals("Cardiology", doctor.getSpecialist());
        assertEquals("john@example.com", doctor.getEmail());
        assertEquals("1234567890", doctor.getPhone());
        assertEquals("pass123", doctor.getPassword());
    }

    @Test
    public void testFullConstructorInitializesAllFields() {
        Doctor doctor = new Doctor(1, "Jane Smith", "1975-05-15", "PhD", "Neurology", "jane@example.com", "0987654321", "securePass");
        assertEquals(1, doctor.getId());
        assertEquals("Jane Smith", doctor.getFullName());
        assertEquals("1975-05-15", doctor.getDateOfBirth());
        assertEquals("PhD", doctor.getQualification());
        assertEquals("Neurology", doctor.getSpecialist());
        assertEquals("jane@example.com", doctor.getEmail());
        assertEquals("0987654321", doctor.getPhone());
        assertEquals("securePass", doctor.getPassword());
    }

    @Test
    public void testSettersUpdateValuesCorrectly() {
        Doctor doctor = new Doctor();
        doctor.setId(5);
        doctor.setFullName("Alice Johnson");
        doctor.setDateOfBirth("1990-03-20");
        doctor.setQualification("DO");
        doctor.setSpecialist("Pediatrics");
        doctor.setEmail("alice@example.com");
        doctor.setPhone("5551234567");
        doctor.setPassword("newPassword");

        assertEquals(5, doctor.getId());
        assertEquals("Alice Johnson", doctor.getFullName());
        assertEquals("1990-03-20", doctor.getDateOfBirth());
        assertEquals("DO", doctor.getQualification());
        assertEquals("Pediatrics", doctor.getSpecialist());
        assertEquals("alice@example.com", doctor.getEmail());
        assertEquals("5551234567", doctor.getPhone());
        assertEquals("newPassword", doctor.getPassword());
    }

    @Test
    public void testGettersReturnNullWhenNotSet() {
        Doctor doctor = new Doctor();
        assertNull(doctor.getFullName());
        assertNull(doctor.getDateOfBirth());
        assertNull(doctor.getQualification());
        assertNull(doctor.getSpecialist());
        assertNull(doctor.getEmail());
        assertNull(doctor.getPhone());
        assertNull(doctor.getPassword());
    }

    @Test
    public void testSetterWithNullValue() {
        Doctor doctor = new Doctor("Test Name", "1990-01-01", "MD", "General", "test@example.com", "1234567890", "password");
        doctor.setFullName(null);
        doctor.setQualification(null);
        doctor.setSpecialist(null);
        doctor.setEmail(null);
        doctor.setPhone(null);
        doctor.setPassword(null);

        assertNull(doctor.getFullName());
        assertNull(doctor.getQualification());
        assertNull(doctor.getSpecialist());
        assertNull(doctor.getEmail());
        assertNull(doctor.getPhone());
        assertNull(doctor.getPassword());
    }
}