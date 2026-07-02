
interface father{
    void study();
}
interface mother{
    void cleaning();
}
class student implements father,mother{
    public void study(){
        System.out.println("i am studying");
    }
    public void cleaning(){
        System.out.println(" i am cleaned");
    }
}

public class main {
    public static void main(String[] args)
    {
        student s = new student();
        s.study();
        s.cleaning();
    }
    
}
