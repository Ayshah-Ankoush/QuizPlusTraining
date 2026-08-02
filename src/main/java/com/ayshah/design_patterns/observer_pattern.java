package com.ayshah.design_patterns;

import java.util.ArrayList;
import java.util.List;

public class observer_pattern {

    static  interface observers{
        public void update(String weather);
    }

    static interface subject{
        void addObserver(observers ob);
        void removeObserver(observers ob);
        void notifyObserver();
    }
    static class weather implements subject{

        private String weather;
        private  final List<observers>observerss = new ArrayList<>();
        @Override
        public void addObserver (observers obs){
            observerss.add(obs);
        }
        @Override
        public void removeObserver(observers obs){
            observerss.remove(obs);
        }
        @Override
        public void notifyObserver(){
            for (observers ob : observerss){
                ob.update(weather);
            }
        }
        public void setWeather(String weather){
            this.weather=weather;
            notifyObserver();
        }

    }
///some examples for observers

    static class phoneObserver implements observers{

        @Override
        public void update(String weather){
            System.out.println(" phone weather is  " +weather);

        }
    }
//each observer has its own reation to the updates
    static class tvObserver implements observers{

        @Override
        public void update(String weather){
            System.out.println(" tv weather is  " +weather);

        }
    }

    /////main



        public static void main(String[] args){

            phoneObserver phone = new phoneObserver();
            tvObserver tv = new tvObserver();

            weather weathers = new weather();


            weathers.addObserver(phone);
            weathers.addObserver(tv);

            weathers.setWeather("sunny");
            weathers.setWeather("rainy");




        }

}
