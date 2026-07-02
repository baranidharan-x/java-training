class maths
{
    double sum(double l,double b)
    {
        return l*b;
    }
    double sum(double a)
    {
        return a*a;
    }
    double sum(double r)
    {
        return 3.14*r*r;
    }
}
public class mat {
    public static void main(String[] args)
    {
        maths m = new maths();
        System.out.println("Rectangel :"+m.sum(2,3));
        System.out.println("Square: "+m.sum(2));
        System.out.println("Circle: "+m.sum(3));
    }
    
}
