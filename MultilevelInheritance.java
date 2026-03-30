class Vehicle{
    void audi(){
        System.out.println("It is FOUR Wheeler");
    }
}
class Car extends Vehicle{
    void Break(){
        System.out.println("Car Uses Brakes to Stop");
    }
}
class Sportscar extends Car{
        void Fast(){
            System.out.println("Fast & Furious");
        }
}

public class MultilevelInheritance{
    public static void main(String[] args){
        Sportscar myobj = new Sportscar();
        myobj.audi();
        myobj.Break();
        myobj.Fast();
    }
}