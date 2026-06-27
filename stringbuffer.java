public class stringbuffer {
    public static void main(String[] args)
    {
        StringBuffer sb= new StringBuffer("Hello");
        sb.append("world");
        System.out.println(sb);

        sb.insert(5,"java");
        System.out.println(sb);

        sb.delete(5,10);
        System.out.println(sb);

        sb.reverse();
        System.out.println(sb);

        sb.length();
        System.out.println(sb.length());
        
    }
    
}
