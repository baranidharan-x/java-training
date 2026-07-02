class animal
{
    animal(String name)
    {
        System.out.println("Animal: "+name);
    }
}
    class dog extends animal{
        dog()
        {
            super("bob");
            System.out.println("Dog constrctor");
        }
    }

public class parameter {
    public static void main(String[] args)
    {
        dog d=new dog();

    }
}
