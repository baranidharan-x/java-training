import java.util.Scanner;

 class inheritance1 {
    String name;
    void showName()
    {
        System.out.println("Name:"+name);

    }
}
class pop extends inheritance1
{
    void inputData()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter dog name:");
        name = sc.nextLine();
    }
    void bark()
    {
        System.out.println("Barking");
    }
}

public class inheritance
{
    public static void main(String[] args)
    {
       pop p = new pop();
       p.inputData();
       p.showName();
       p.bark();
    }
}

