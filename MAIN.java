class Entity{

    public void performAction(){
        System.out.println("Entity does something.");
    }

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

