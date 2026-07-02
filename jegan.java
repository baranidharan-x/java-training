abstract class bank
{
    abstract void getinterestrate();
    void bankinfo()
    {
        System.out.println("bank interest shown");
    }
}
class sbi extends bank
{
    void bank()
    {
        System.out.println("interst of sbi");
    }
}
class icici extends sbi{
    void bank()
    {
        System.out.println("interst of icici");
    }
}

    public class jegan {
        public static void main(String[] args) {
            sbi s= new sbi();
            s.bankinfo();
            s.bank();

            icici i = new icici();
            i.bankinfo();
            i.bank();
            
        }
    }


    

