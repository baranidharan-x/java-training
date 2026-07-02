interface Payment
{
    void pay();
}

class UPI implements Payment
{
    public void pay()
    {
        System.out.println("Payment done using UPI");
    }
}

class Card implements Payment
{
    public void pay()
    {
        System.out.println("Payment done using Card");
    }
}

class Cash implements Payment
{
    public void pay()
    {
        System.out.println("Payment done using Cash");
    }
}


public class payment {
     public static void main(String[] args)
    {
       Cash c = new Cash();
       c.pay();

       
    }
}
