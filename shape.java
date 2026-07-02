 class shape1 {
    void draw()//parent
    {
        System.out.println("Drawing shape");
    }
}
class circle extends shape1{
    void area()   //child1
    {
        System.out.println("Cricle area");
    }
}

class square extends shape1{ //child 2
    void area()
    {
        System.out.println("Square area");
    }
}
    public class shape
    {
    public static void main(String[] args)
    {
        circle c =new circle();
        c.draw();
        c.area();

        System.out.println();

        square s=new square();
        s.draw();
        s.area();
    }
}