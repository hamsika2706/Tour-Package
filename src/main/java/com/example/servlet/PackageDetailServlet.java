package com.example.servlet;

import com.example.dao.TourPackageDAO;
import com.example.model.TourPackage;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/package-detail")
public class PackageDetailServlet extends HttpServlet {
    private final TourPackageDAO dao = new TourPackageDAO();
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id");
        if (id != null) {
            TourPackage tp = dao.findById(Long.parseLong(id));
            req.setAttribute("packageDetail", tp);
            req.getRequestDispatcher("/WEB-INF/views/detail.jsp").forward(req, resp);
        } else {
            resp.sendRedirect(req.getContextPath() + "/packages");
        }
    }
}
