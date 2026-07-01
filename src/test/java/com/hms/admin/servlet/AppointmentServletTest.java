package com.hms.admin.servlet;

import com.hms.dao.AppointmentDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Appointment;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import static org.mockito.Mockito.*;

class AppointmentServletTest {

    private AppointmentServlet servlet;
    private HttpServletRequest request;
    private HttpServletResponse response;
    private HttpSession session;
    private AppointmentDAO appointmentDAO;
    private MockedStatic<DBConnection> dbConnectionMockedStatic;

    @BeforeEach
    void setUp() {
        servlet = new AppointmentServlet();
        request = mock(HttpServletRequest.class);
        response = mock(HttpServletResponse.class);
        session = mock(HttpSession.class);
        appointmentDAO = mock(AppointmentDAO.class);

        when(request.getSession()).thenReturn(session);
        when(request.getParameter("userId")).thenReturn("1");
        when(request.getParameter("fullName")).thenReturn("John Doe");
        when(request.getParameter("gender")).thenReturn("Male");
        when(request.getParameter("age")).thenReturn("30");
        when(request.getParameter("appointmentDate")).thenReturn("2025-04-01");
        when(request.getParameter("email")).thenReturn("john.doe@example.com");
        when(request.getParameter("phone")).thenReturn("1234567890");
        when(request.getParameter("diseases")).thenReturn("Headache");
        when(request.getParameter("doctorNameSelect")).thenReturn("101");
        when(request.getParameter("address")).thenReturn("123 Main St");

        dbConnectionMockedStatic = mockStatic(DBConnection.class);
        when(DBConnection.getConn()).thenReturn(mock(java.sql.Connection.class));
    }

    @Test
    void doPost_SuccessfulAppointment_AddsAppointmentAndRedirectsToSuccessPage() throws ServletException, IOException {
        when(appointmentDAO.addAppointment(any(Appointment.class))).thenReturn(true);

        try (MockedStatic<AppointmentDAO> appointmentDAOMockedStatic = mockStatic(AppointmentDAO.class)) {
            appointmentDAOMockedStatic.when(() -> AppointmentDAO.class);
            AppointmentDAO appointmentDAOInstance = mock(AppointmentDAO.class);
            appointmentDAOMockedStatic.when(() -> new AppointmentDAO(any())).thenReturn(appointmentDAOInstance);
            when(appointmentDAOInstance.addAppointment(any(Appointment.class))).thenReturn(true);

            servlet.doPost(request, response);

            verify(session).setAttribute("successMsg", "Appointment is recorded Successfully.");
            verify(response).sendRedirect("user_appointment.jsp");
        }
    }

    @Test
    void doPost_FailedAppointment_SetsErrorMessageAndRedirectsToErrorPage() throws ServletException, IOException {
        when(appointmentDAO.addAppointment(any(Appointment.class))).thenReturn(false);

        try (MockedStatic<AppointmentDAO> appointmentDAOMockedStatic = mockStatic(AppointmentDAO.class)) {
            appointmentDAOMockedStatic.when(() -> AppointmentDAO.class);
            AppointmentDAO appointmentDAOInstance = mock(AppointmentDAO.class);
            appointmentDAOMockedStatic.when(() -> new AppointmentDAO(any())).thenReturn(appointmentDAOInstance);
            when(appointmentDAOInstance.addAppointment(any(Appointment.class))).thenReturn(false);

            servlet.doPost(request, response);

            verify(session).setAttribute("errorMsg", "Something went wrong on server!");
            verify(response).sendRedirect("user_appointment.jsp");
        }
    }

    @Test
    void doPost_InvalidUserIdParameter_ThrowsNumberFormatException() throws ServletException, IOException {
        when(request.getParameter("userId")).thenReturn("invalid");

        assertThrows(NumberFormatException.class, () -> servlet.doPost(request, response));
    }

    @Test
    void doPost_InvalidDoctorIdParameter_ThrowsNumberFormatException() throws ServletException, IOException {
        when(request.getParameter("doctorNameSelect")).thenReturn("invalid");

        assertThrows(NumberFormatException.class, () -> servlet.doPost(request, response));
    }
}