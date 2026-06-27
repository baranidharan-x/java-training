public class sum9 {
     public static void main(String[] args) {
        int[] arr={2,7,11,15};
        int key =9;
        
        for(int i = 0; i < arr.length; i++) 
        {
        for(int j= 1;j<arr.length;j++)
        {
            if(key == (arr[i]+arr[j]))
                System.out.println(+arr[i] + " " + arr[j]);

    }}

     }
    
}
