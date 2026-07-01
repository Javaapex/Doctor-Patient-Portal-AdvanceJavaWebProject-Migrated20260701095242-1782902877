package com.hms.admin.servlet;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AdminLogoutServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private HttpSession session;

    @InjectMocks
    private AdminLogoutServlet servlet;

    @BeforeEach
    public void setup() {
        when(request.getSession()).thenReturn(session);
    }

    @Test
    public void testDoGet_SessionNotNull() throws ServletException, IOException {
        // Arrange
        when(session.getAttribute("adminObj")).thenReturn("adminObjValue");

        // Act
        servlet.doGet(request, response);

        // Assert
        verify(session).removeAttribute("adminObj");
        verify(session).setAttribute("successMsg", "Admin Logout Successfully");
        verify(response).sendRedirect("admin_login.jsp");
    }

    @Test
    public void testDoGet_SessionNull() throws ServletException, IOException {
        // Arrange
        when(session.getAttribute("adminObj")).thenReturn(null);

        // Act
        servlet.doGet(request, response);

        // Assert
        verify(session).removeAttribute("adminObj");
        verify(session).setAttribute("successMsg", "Admin Logout Successfully");
        verify(response).sendRedirect("admin_login.jsp");
    }

    @Test
    public void testDoGet_RequestSessionNull() throws ServletException, IOException {
        // Arrange
        when(request.getSession()).thenReturn(null);

        // Act and Assert
        assertThrows(NullPointerException.class, () -> servlet.doGet(request, response));
    }

    @Test
    public void testDoGet_ResponseNull() throws ServletException, IOException {
        // Arrange
        when(request.getSession()).thenReturn(session);
        when(response).thenThrow(NullPointerException.class);

        // Act and Assert
        assertThrows(NullPointerException.class, () -> servlet.doGet(request, response));
    }
}