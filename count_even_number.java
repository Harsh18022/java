public class count_even_number {
    public static void main(String arg[]){
         int[] arr = {1,2,3,4,5,6,7,8,9,10,15,19,17,13,20,18,16};
         int count =0;
         for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                count++;
            }
        }
        System.out.println(count);

    }
}
