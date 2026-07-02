    class A{
    void display()
    {
        System.out.println("Dispaly from A");

    }
}
class B extends A{
    void display()
    {
        System.out.println("Display from B");
    }
}


class c extends A{
    void dispaly()
    {
        System.out.println("Display from c ");
    }
}
public class multipleinheritance
{
    public static void main(String[] args)
    {
        c obj = new c();
        obj.dispaly();
    }
}

    