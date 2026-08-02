package com.ayshah.design_patterns;

public class builder {
    //product (for example computer)
    static class computer{
    private String cpu;
    private String ram ;
    private String storage ;

        public void setCpu(String cpu) {
            this.cpu = cpu;
        }

        public void setRam(String ram) {
            this.ram = ram;
        }

        public void setStorage(String storage) {
            this.storage = storage;
        }

        public void displayInfo()
        {
            System.out.println("Computer Configuration:\n"
                    + "CPU: " + cpu + "\n"
                    + "RAM: " + ram + "\n"
                    + "Storage: " + storage + "\n");
        }

    }
//build interface
    static  interface builde {
        public void buildCpu();
        public void buildRam();
        public void buildStorage();
        computer getResult();

    }

//concrete product
    static class gamingComputer implements builde {
        computer computer = new computer();
        @Override
        public void buildCpu (){
            computer.setCpu("Gaming CPU");

        }
        @Override
        public void buildRam(){
            computer.setRam("19GB");
        }
        @Override
        public void buildStorage(){
            computer.setStorage("1TB");
        }
        @Override
        public computer getResult(){
            return computer;
        }

    }

    static class computerDirector{
        public void constructor(builde builde){
            builde.buildCpu();
            builde.buildRam();
            builde.buildStorage();

        }
    }
    public static void main(String[] args){

        gamingComputer gaming = new gamingComputer();
        computerDirector director = new computerDirector();

        director.constructor(gaming);
        computer comp= gaming.getResult();

        comp.displayInfo();
    }

}
