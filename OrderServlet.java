package com.mycompany.campusfoodsystem.servlet;

import com.mycompany.campusfoodsystem.dao.OrderDAO;
import com.mycompany.campusfoodsystem.model.User;
import com.google.gson.Gson;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class OrderServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        if(user == null){
            response.getWriter().write("{\"status\":\"fail\",\"message\":\"User not logged in\"}");
            return;
        }

        try {
            String foodName = request.getParameter("foodName");
            String canteen = request.getParameter("canteen");
            double price = Double.parseDouble(request.getParameter("price"));
            String upiId = request.getParameter("upiId");

            OrderDAO orderDAO = new OrderDAO();
            boolean success = orderDAO.placeOrder(user.getId(), foodName, canteen, price, upiId);

            if(success){
                // Dynamic 10-15 min pickup time
                int mins = 10 + new Random().nextInt(6); // 10-15
                LocalTime pickUpTime = LocalTime.now().plusMinutes(mins);
                String pickTimeStr = pickUpTime.format(DateTimeFormatter.ofPattern("HH:mm"));

                // Send JSON response
                Gson gson = new Gson();
                String json = gson.toJson(new ResponseMessage("success", "Order placed! Come and pick by " + pickTimeStr));
                response.getWriter().write(json);
            } else {
                Gson gson = new Gson();
                String json = gson.toJson(new ResponseMessage("fail", "Order placement failed"));
                response.getWriter().write(json);
            }

        } catch(Exception e){
            e.printStackTrace();
            Gson gson = new Gson();
            String json = gson.toJson(new ResponseMessage("fail", "Something went wrong"));
            response.getWriter().write(json);
        }
    }

    // Inner class for JSON response
    class ResponseMessage {
        String status;
        String message;
        public ResponseMessage(String status, String message){
            this.status = status;
            this.message = message;
        }
    }
}
