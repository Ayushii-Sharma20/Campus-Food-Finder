package com.mycompany.campusfoodsystem.servlet;

import com.mycompany.campusfoodsystem.model.FoodReview;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;

@WebServlet("/submit-review")
public class SubmitReviewServlet extends HttpServlet {

    // In-memory storage for demo purposes
    private static Map<Integer, List<FoodReview>> reviewMap = new HashMap<>();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int foodId = Integer.parseInt(request.getParameter("foodId"));
        List<FoodReview> reviews = reviewMap.getOrDefault(foodId, new ArrayList<>());

        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        out.print("[");
        for(int i=0;i<reviews.size();i++){
            FoodReview r = reviews.get(i);
            out.print("{\"userName\":\""+r.getUserName()+"\",\"rating\":"+r.getRating()+",\"comment\":\""+r.getComment()+"\"}");
            if(i<reviews.size()-1) out.print(",");
        }
        out.print("]");
        out.flush();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int foodId = Integer.parseInt(request.getParameter("foodId"));
        String userName = request.getParameter("userName");
        int rating = Integer.parseInt(request.getParameter("rating"));
        String comment = request.getParameter("comment");

        FoodReview review = new FoodReview();
        review.setFoodId(foodId);
        review.setUserName(userName);
        review.setRating(rating);
        review.setComment(comment);

        reviewMap.putIfAbsent(foodId, new ArrayList<>());
        reviewMap.get(foodId).add(review);

        // Return updated list as JSON
        doGet(request, response);
    }
}
