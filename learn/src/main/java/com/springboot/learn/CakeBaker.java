package com.springboot.learn;

import com.springboot.learn.Service.Frosting;
import com.springboot.learn.Service.Syrup;

public class CakeBaker {

        private final Frosting frosting;

        private final Syrup syrup;

    public CakeBaker(Frosting frosting, Syrup syrup) {
        this.frosting = frosting;
        this.syrup = syrup;
    }

    public void bakeCake(){
                String result = "Cake with Syrup =" + syrup.getSyrupType() +" and Frosting =" + frosting.getFrostingType();
                System.out.println(result);
        }
}
