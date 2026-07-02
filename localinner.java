class a
{
    void show()
    {
        class b
        {
            void display()
            {
                System.out.println("hello local inner class");
            }
        }
        b B=new b();
        
       B.display();
    }
}
public class localinner {
    public static void main(String[] args)
    {
        a obj=new a();
        obj.show();
    }
}
