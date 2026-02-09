package com.mycompany.campusfoodsystem.servlet;

import com.mycompany.campusfoodsystem.model.CartItem;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/CartServlet")
public class CartServlet extends HttpServlet {

    @SuppressWarnings("unchecked")
    private List<CartItem> getCart(HttpSession session) {
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null) {
            cart = new ArrayList<>();
            session.setAttribute("cart", cart);
        }
        return cart;
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // action = add | remove | update
        String action = request.getParameter("action");
        HttpSession session = request.getSession();
        List<CartItem> cart = getCart(session);

        if ("add".equals(action)) {
            int foodId = Integer.parseInt(request.getParameter("foodId"));
            String name = request.getParameter("name");
            double price = Double.parseDouble(request.getParameter("price"));
            String image = request.getParameter("imageUrl");
            String canteen = request.getParameter("canteen");

            // check if already present -> increment quantity
            boolean found = false;
            for (CartItem ci : cart) {
                if (ci.getFoodId() == foodId) {
                    ci.setQuantity(ci.getQuantity() + 1);
                    found = true;
                    break;
                }
            }
            if (!found) {
                cart.add(new CartItem(foodId, name, price, 1, image, canteen));
            }
            session.setAttribute("cart", cart);
            response.sendRedirect(request.getContextPath() + "/CartServlet"); // show cart
            return;
        }

        if ("remove".equals(action)) {
            int foodId = Integer.parseInt(request.getParameter("foodId"));
            cart.removeIf(ci -> ci.getFoodId() == foodId);
            session.setAttribute("cart", cart);
            response.sendRedirect(request.getContextPath() + "/CartServlet");
            return;
        }

        if ("update".equals(action)) {
            int foodId = Integer.parseInt(request.getParameter("foodId"));
            int qty = Integer.parseInt(request.getParameter("quantity"));
            for (CartItem ci : cart) {
                if (ci.getFoodId() == foodId) {
                    ci.setQuantity(Math.max(1, qty));
                    break;
                }
            }
            session.setAttribute("cart", cart);
            response.sendRedirect(request.getContextPath() + "/CartServlet");
            return;
        }

        // default: view cart
        response.sendRedirect(request.getContextPath() + "/CartServlet");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        HttpSession session = request.getSession();
        List<CartItem> cart = getCart(session);
        request.setAttribute("cartItems", cart);

        // calculate total
        double total = 0.0;
        for (CartItem ci : cart) total += ci.getTotal();
        request.setAttribute("cartTotal", total);

        request.getRequestDispatcher("/cart.jsp").forward(request, response);
    }
}
