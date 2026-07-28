package com.ayshah.design_patterns;

public class singletone {

    public static singletone instance ;

    private singletone(){

    }

    public static singletone getInstance(){
        if (instance==null){
            instance = new singletone();
        }
        return instance;
    }
}
