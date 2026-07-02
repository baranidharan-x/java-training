
class notification
{
    void send()
    {
        System.out.println("msg send");
    }
}
class email extends notification
{
    @Override
    void send()
    {
      System.out.println("msg sended by email");
    }
}
class sms extends notification
{
    @Override
    void send()
    {
        System.out.println("msg sended by sms");
    }
}
class whatsapp extends notification
{
    @Override
    void send()
    {
        System.out.println("msg sended by wb");
    }
}
public class poly {
    public static void main(String[] args)
    {
        notification n;

        n = new email();
        n.send();

        n = new sms();
        n.send();

        n = new whatsapp();
        n.send();
    }
}
