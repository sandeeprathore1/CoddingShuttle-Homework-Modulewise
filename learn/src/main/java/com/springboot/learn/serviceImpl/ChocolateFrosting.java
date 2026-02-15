package com.springboot.learn.serviceImpl;

import com.springboot.learn.Service.Frosting;

public class ChocolateFrosting implements Frosting {

    @Override
    public String getFrostingType() {
        return "Chocolate";
    }
}
