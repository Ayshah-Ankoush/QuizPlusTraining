package com.ayshah.design_patterns;

public class factory_method {
    static  interface product {
        void operation();

    }

    static class productA implements product{

        @Override
        public void operation (){
            System.out.println("productA");
        }
    }
    static class productB implements product{

        @Override
        public void  operation (){
            System.out.println("productB");
        }
    }

    static abstract  class creator {
        public abstract product creatProduct();//this is the factory method

        public void doWork(){
            product product = creatProduct();
            product.operation();

        }
    }
    static  class creatorA extends creator {

        @Override
        public product creatProduct(){
                return  new productA();
        }

    }

    static class creatorB extends creator{
        @Override
        public product creatProduct(){
            return new productB();
        }

    }


    public static void main(String[] args){

        creator creator = new creatorA();
        creator.doWork();

    }
}
