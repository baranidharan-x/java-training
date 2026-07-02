class food
{
    void taste()
    {
     System.out.println("normal taste");
    }
}
public class anomo {
    public static void main(String[] args)
    {
        food myOrder = new food()
        {
            @Override
            void taste()
            {
                System.out.println("extra spicy");
            }
        };
        myOrder.taste();
    }
    
}
