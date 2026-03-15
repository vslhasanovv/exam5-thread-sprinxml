package com.example.exam5;

public class CarDI {
    private Engine engine;

    public void setEngine(Engine engine){
        this.engine = engine;
    }

    public void drive(){
        engine.start();
    }
}
