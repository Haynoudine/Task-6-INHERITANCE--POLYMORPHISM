// Entity: Base class demonstrating polymorphism
class Entity{
    // Method overridden in child classes (runtime polymorphism
    public void performAction(){
        System.out.println("Entity does something.");
    }

    // Method overloading: same method name, different parameters
    public void displayDetails(){
        System.out.println("General entity details.");
    }

    public void displayDetails(String detail){
        System.out.println(detail);
    }
}

class Robot extends Entity{

    @Override
    public void performAction(){
        System.out.println("Robot is working.");
    }
}

class Animal extends Entity{

    @Override
    public void performAction(){
        System.out.println("Animal is moving.");
    }
}

class Human extends Entity {

    @Override
    public void performAction() {
        System.out.println("Human is thinking.");
    }
}

public class MAIN {

    public static void showAction(Entity e) {
    e.performAction();
    }

    public static void main(String[] args) {

        Robot r = new Robot();
        Animal a = new Animal();
        Human h = new Human();

        r.performAction();
        a.performAction();
        h.performAction();
        
        r.displayDetails();
        r.displayDetails("Robot: metal body");

        a.displayDetails();
        a.displayDetails("Animal: fur and tail");

        h.displayDetails();
        h.displayDetails("Human: intelligent species");

        showAction(r);
        showAction(a);
        showAction(h);
    }
}

