package com.example.servlet;

import com.example.dao.TourPackageDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/package-delete")
public class PackageDeleteServlet extends HttpServlet {
    private final TourPackageDAO dao = new TourPackageDAO();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id");
        if (id != null && !id.isEmpty()) dao.delete(Long.parseLong(id));
        resp.sendRedirect(req.getContextPath() + "/packages");
    }
}
