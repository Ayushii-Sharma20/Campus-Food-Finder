package com.mycompany.campusfoodsystem.servlet;

import com.mycompany.campusfoodsystem.dao.CanteenDAO;
import com.mycompany.campusfoodsystem.model.Canteen;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@WebServlet("/canteens")
public class CanteenListServlet extends HttpServlet {
    private final CanteenDAO canteenDAO = new CanteenDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Canteen> canteens = null;
        canteens = canteenDAO.getAllCanteens();
        request.setAttribute("canteens", canteens);
        request.getRequestDispatcher("/canteens.jsp").forward(request, response);
    }
}
