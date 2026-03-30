class Animal{
    void eat(){
        System.out.println("Animal Eats Food");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("Dog Barks");
    }
}
public class SingleInheritance{
    public static void main(String[] args){
        Dog myobj = new Dog();
        myobj.eat();
        myobj.bark();
    }
}