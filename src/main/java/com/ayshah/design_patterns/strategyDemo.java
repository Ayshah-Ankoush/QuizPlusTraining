package com.ayshah.design_patterns;

public class strategyDemo{
    // strategy interface
    interface  strategyInterface {
        void execute();
    }

//strategy A

    static class  strategyA implements strategyInterface{

        @Override
        public void execute(){
            System.out.println("strategyA");
        }
    }
// strategy B
    static class strategyB implements strategyInterface{
        @Override
        public void execute(){
            System.out.println("strategyB");
        }
    }
// context

    static class context{

        private strategyInterface strategy ;

        public context(strategyInterface strategy){
            this.strategy=strategy;
        }
        public void setStrategy(strategyInterface strategy){
            this.strategy=strategy;
        }

        public void performTask(){
            strategy.execute();
        }

    }


    //client

    public static void main(String[] args) {
        context contx = new context(new strategyA());

        contx.performTask();

        contx.setStrategy(new strategyB());

        contx.performTask();
    }

}

