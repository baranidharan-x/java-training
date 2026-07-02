class animal
{
    String color ="white";

}
class dog extends animal{
    String color="blue";
    void dispaly()
    {
        System.out.println("child class: "+color);
        System.out.println("parent class: "+super.color);
    }
} 
public class sup {
    public static void main(String[] args)
    {
        dog d=new dog();
        d.dispaly();
    }
}
