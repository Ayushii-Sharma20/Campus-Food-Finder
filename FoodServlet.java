package com.mycompany.campusfoodsystem.servlet;

import com.mycompany.campusfoodsystem.dao.FoodItemDAO;
import com.mycompany.campusfoodsystem.model.FoodItem;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/food-items")
public class FoodServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String canteenIdParam = request.getParameter("canteenId");
        if (canteenIdParam == null || canteenIdParam.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Canteen ID is missing");
            return;
        }

        int canteenId;
        try {
            canteenId = Integer.parseInt(canteenIdParam);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid Canteen ID");
            return;
        }

        // ✅ Correct DAO method call
        FoodItemDAO foodDAO = new FoodItemDAO();
        List<FoodItem> menuItems = foodDAO.getItemsByCanteenId(canteenId);

        // Forward data to JSP
        request.setAttribute("menuItems", menuItems);
        request.getRequestDispatcher("Menu.jsp").forward(request, response);
    }
}
