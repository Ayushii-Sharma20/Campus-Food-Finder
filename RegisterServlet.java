package com.mycompany.campusfoodsystem.servlet;

import com.mycompany.campusfoodsystem.dao.UserDAO;
import com.mycompany.campusfoodsystem.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (userDAO.getUserByUsername(username) != null) {
            request.setAttribute("errorMessage", "Username already exists. Try another.");
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }

        // Create user with role = "student"
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole("student");

        userDAO.addUser(user);

        // Forward to login.jsp with success message
        request.setAttribute("successMessage", "Registration successful! Please login.");
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("register.jsp");
    }
}
