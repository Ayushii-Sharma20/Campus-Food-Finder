package com.mycompany.campusfoodsystem.servlet;

import com.mycompany.campusfoodsystem.dao.FoodItemDAO;
import com.mycompany.campusfoodsystem.dao.CanteenDAO;
import com.mycompany.campusfoodsystem.model.FoodItem;
import com.mycompany.campusfoodsystem.model.Canteen;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class MenuServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        // Handle canteenId safely
        int canteenId = 1; // default
        String canteenParam = request.getParameter("canteenId");
        if (canteenParam != null) {
            try {
                canteenId = Integer.parseInt(canteenParam);
            } catch (NumberFormatException e) {
                canteenId = 1;
            }
        }

        // Fetch menu items
        FoodItemDAO dao = new FoodItemDAO();
        List<FoodItem> items = dao.getItemsByCanteenId(canteenId);
        request.setAttribute("items", items); // JSTL will use ${items}

        // Optional: fetch canteen name dynamically
        CanteenDAO cDao = new CanteenDAO();
        Canteen c = cDao.getCanteenById(canteenId);
        request.setAttribute("canteenName", c != null ? c.getName() : "Cafeteria Menu");

        // Forward to JSP
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}
