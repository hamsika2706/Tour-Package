package com.example.servlet;

import com.example.dao.TourPackageDAO;
import com.example.model.TourPackage;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/shortlist")
public class ShortlistServlet extends HttpServlet {
    private final TourPackageDAO dao = new TourPackageDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        List<Long> shortlist = (List<Long>) session.getAttribute("shortlist"); 
        if (shortlist == null) { shortlist = new ArrayList<>(); session.setAttribute("shortlist", shortlist); }
        List<TourPackage> items = new ArrayList<>();
        for (Long id : shortlist) {
            TourPackage tp = dao.findById(id);
            if (tp != null) items.add(tp);
        }
        req.setAttribute("shortlistedPackages", items);
        req.getRequestDispatcher("/WEB-INF/views/shortlist.jsp").forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action"); // add or remove
        Long id = null;
        try { id = Long.parseLong(req.getParameter("id")); } catch(Exception ignored) {}
        HttpSession session = req.getSession();
        List<Long> shortlist = (List<Long>) session.getAttribute("shortlist"); 
        if (shortlist == null) { shortlist = new ArrayList<>(); session.setAttribute("shortlist", shortlist); }

        if ("add".equals(action) && id != null) {
            if (!shortlist.contains(id)) shortlist.add(id);
        } else if ("remove".equals(action) && id != null) {
            shortlist.remove(id);
        }
        resp.sendRedirect(req.getContextPath() + "/shortlist");
    }
}
