/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.campusfoodsystem.model;

/**
 *
 * @author Ayushi Sharma
 */

public class Rating {
    private int id, foodId, score;
    private String userEmail, review;
    public Rating(int id,int foodId,String userEmail,int score,String review){
        this.id=id; this.foodId=foodId; this.userEmail=userEmail; this.score=score; this.review=review;
    }
    public int getId(){ return id; }
    public int getFoodId(){ return foodId; }
    public String getUserEmail(){ return userEmail; }
    public int getScore(){ return score; }
    public String getReview(){ return review; }
}
