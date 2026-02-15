package com.springboot.learn.serviceImpl;

import com.springboot.learn.Service.Syrup;

public class StrawberrySyrup implements Syrup {
    @Override
    public String getSyrupType() {
        return "Strawberry";
    }
}
