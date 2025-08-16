package com.swabhav.quiz_application;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.http.*;

public class AddSectionServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        HttpSession session = request.getSession(false);
        if (session == null || !"ADMIN".equals(session.getAttribute("role"))) {
            response.sendRedirect("adminLogin.html");
            return;
        }
        response.sendRedirect("addSection.html");
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String name = request.getParameter("sectionName");
        try (Connection con = DBUtility.getConnection();
             PreparedStatement ps = con.prepareStatement("INSERT INTO sections (section_name) VALUES (?)")) {
            ps.setString(1, name);
            ps.executeUpdate();
            response.sendRedirect("addSection.html?msg=Section+added");
        } catch (Exception e) {
            response.sendRedirect("addSection.html?err=Unable+to+add");
        }
    }
}
