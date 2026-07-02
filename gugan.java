abstract class animal
{
 abstract void sound();
 void eat()
{
    System.out.println("animal eating");
}
}
class dog extends animal{
    void sound()
    {
        System.out.println("Dog barks");
    }
}

public class gugan {
    public static void main(String[] args)
    {
        dog d= new dog();
        d.eat();
        d.sound();
    }
}
