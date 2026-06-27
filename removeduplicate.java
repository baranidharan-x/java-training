public class removeduplicate {
    public static void main(String[] args) {
        int[] arr = {1,4,2,2,3,4,1};
{
            boolean duplicate = false;

            for(int j = 0; j < i; j++) {
                if(arr[i] == arr[j]) {
                    duplicate = true;
                    break;
                }
            }

            if(!duplicate) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}

