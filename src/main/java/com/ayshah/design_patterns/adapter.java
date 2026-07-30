package com.ayshah.design_patterns;

public class adapter {
//target
    static  interface printer{
        void print();
    }//this what the user write
/////adaptee
    static class lagecyPrinter{
        void printer(){
            System.out.println("lagecyPrinter printing ...");
        }
    }
//adapter
    static class adapt implements printer{
        lagecyPrinter lagecyPrinter = new lagecyPrinter();

        public void adapt(lagecyPrinter lagecyPrinter){
            this.lagecyPrinter=lagecyPrinter;
        }
        @Override
        public void print(){
            lagecyPrinter.printer();
        }

    }


    public static void main(String[] args){
        adapt adapter = new adapt();
        adapter.print();
    }
}
