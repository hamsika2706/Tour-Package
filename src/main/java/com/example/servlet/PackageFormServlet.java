package com.example.servlet;

import com.example.dao.TourPackageDAO;
import com.example.model.TourPackage;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;

@WebServlet("/package-form")
public class PackageFormServlet extends HttpServlet {
    private final TourPackageDAO dao = new TourPackageDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id");
        if (id != null) {
            TourPackage tp = dao.findById(Long.parseLong(id));
            req.setAttribute("package", tp);
        }
        req.getRequestDispatcher("/WEB-INF/views/form.jsp").forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String id = req.getParameter("id");
        TourPackage tp = new TourPackage();
        if (id != null && !id.isEmpty()) tp.setId(Long.parseLong(id));
        tp.setPackageName(req.getParameter("packageName"));
        tp.setLocation(req.getParameter("location"));
        tp.setDurationDays(Integer.valueOf(req.getParameter("durationDays")));
        tp.setPricePerPerson(Double.valueOf(req.getParameter("pricePerPerson")));
        tp.setTheme(req.getParameter("theme"));
        try { tp.setAvailableFrom(LocalDate.parse(req.getParameter("availableFrom"))); } catch(Exception ignored) {}
        try { tp.setAvailableTo(LocalDate.parse(req.getParameter("availableTo"))); } catch(Exception ignored) {}
        tp.setDescription(req.getParameter("description"));

        if (tp.getId() == null) dao.save(tp); else dao.update(tp);
        resp.sendRedirect(req.getContextPath() + "/packages");
    }
}
