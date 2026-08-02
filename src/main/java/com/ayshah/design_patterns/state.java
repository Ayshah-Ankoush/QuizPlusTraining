package com.ayshah.design_patterns;

public class state {

    static interface states {
        public void handleReq();
    }
    static class stateA implements states{
        @Override
        public void handleReq(){
            System.out.println("this is stateA :-)");
        }
    }
    static class stateB implements states{

        @Override
        public void handleReq(){
            System.out.println("this is stateB ^_^");

        }
    }

    static class context{
        private states currentState;
        public void setCurrentState(states currentState1){
            this.currentState = currentState1;
        }
        void request(){
            currentState.handleReq();
        }
    }

    public static void main(String[] args){
        context contx = new context();
        contx.setCurrentState(new stateA());
        contx.request();
        contx.setCurrentState(new stateB());
        contx.request();


    }
}
