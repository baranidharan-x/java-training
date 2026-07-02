class car
{
    static String company="bmw";
    static class engine
    {
        void start()
        {
            System.out.println("Engine started");
            System.out.println("company: "+company);
        }
    }
}
public class staticinner {
    public static void  main(String[] args)
    {
        car.engine e=new car.engine();
     e.start();
    }
}
