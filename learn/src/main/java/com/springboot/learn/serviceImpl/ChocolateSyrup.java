package com.springboot.learn.serviceImpl;

import com.springboot.learn.Service.Syrup;

public class ChocolateSyrup implements Syrup {
    @Override
    public String getSyrupType() {
        return "Chocolate";
    }
}
