public class car extends vehical {
    void drive()
    {
      System.out.println("car going:");
    }
    public static void main(String[] args) {
        vehical v = new vehical();
        car c = new car();
        v.start();
        c.drive();
        
    }
}
