package com.springboot.learn.serviceImpl;

import com.springboot.learn.Service.Frosting;

public class StrawberryFrosting implements Frosting {
    @Override
    public String getFrostingType() {
        return "Strawberry";
    }
}
