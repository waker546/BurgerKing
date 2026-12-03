package com.thebighutch.burgerking;

import android.graphics.drawable.Drawable;

public class MenuItem {
    private double price;
    private Drawable foodPic;
    private String name;
    public MenuItem(double c,Drawable pic,String n){
        price=c;
        foodPic=pic;
        name=n;
    }
    public String getName(){
        return name;
    }

    public double getPrice() {
        return price;
    }

    public Drawable getFoodPic() {
        return foodPic;
    }
}
