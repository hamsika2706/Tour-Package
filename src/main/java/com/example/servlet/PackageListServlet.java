package com.example.servlet;

import com.example.dao.TourPackageDAO;
import com.example.model.TourPackage;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/packages")
public class PackageListServlet extends HttpServlet {
    private final TourPackageDAO dao = new TourPackageDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String location = req.getParameter("location");
        String theme = req.getParameter("theme");
        Integer minD = null, maxD = null;
        try { if (req.getParameter("minDuration") != null && !req.getParameter("minDuration").isEmpty()) minD = Integer.parseInt(req.getParameter("minDuration")); } catch(Exception ignored) {}
        try { if (req.getParameter("maxDuration") != null && !req.getParameter("maxDuration").isEmpty()) maxD = Integer.parseInt(req.getParameter("maxDuration")); } catch(Exception ignored) {}

        List<TourPackage> list = dao.filter(location, theme, minD, maxD);
        req.setAttribute("packages", list);
        req.getRequestDispatcher("/WEB-INF/views/list.jsp").forward(req, resp);
    }
}
